package controller;

import dao.MobileDAO;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Mobile;
import model.User;

// Lắng nghe yêu cầu từ cả trang của User (/mobile) và trang của Staff (/staff)
@WebServlet(name = "MobileController", urlPatterns = {"/mobile", "/staff"})
public class MobileController extends HttpServlet {

    private final MobileDAO mobileDAO = new MobileDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        // 1. Kiểm tra đăng nhập
        if (user == null) {
            response.sendRedirect("login");
            return;
        }

        String action = request.getParameter("action");

        // 2. Xác định hành động mặc định dựa trên vai trò
        if (action == null) {
            action = user.isUser() ? "search" : "list";
        }

        try {
            switch (action) {
                case "list": // Dành cho Staff: Tải lại và hiển thị danh sách
                    if (user.isStaff()) {
                        List<Mobile> mobileList = mobileDAO.getAllMobiles();
                        request.setAttribute("mobileList", mobileList);
                        request.getRequestDispatcher("staff.jsp").forward(request, response);
                    } else {
                        response.sendRedirect("mobile?action=search"); // User không có quyền, đẩy về trang search
                    }
                    break;

                case "search":
                    if (user.isUser()) {
                        // User: tìm theo giá
                        String minPriceStr = request.getParameter("min");
                        String maxPriceStr = request.getParameter("max");
                        List<Mobile> mobiles;
                        if (minPriceStr != null && maxPriceStr != null && !minPriceStr.isEmpty() && !maxPriceStr.isEmpty()) {
                            double minPrice = Double.parseDouble(minPriceStr);
                            double maxPrice = Double.parseDouble(maxPriceStr);
                            mobiles = mobileDAO.getMobileInRange(minPrice, maxPrice);
                        } else {
                            mobiles = mobileDAO.getAllMobiles();
                        }
                        request.setAttribute("mobileList", mobiles);
                        request.getRequestDispatcher("mobileSearch.jsp").forward(request, response);
                    } else if (user.isStaff()) {
                        // Staff: tìm theo keyword (id hoặc tên)
                        String keyword = request.getParameter("keyword");
                        List<Mobile> mobileList;
                        if (keyword != null && !keyword.trim().isEmpty()) {
                            mobileList = mobileDAO.searchByKeyword(keyword.trim());
                        } else {
                            mobileList = mobileDAO.getAllMobiles();
                        }
                        request.setAttribute("mobileList", mobileList);
                        request.getRequestDispatcher("staff.jsp").forward(request, response);
                    } else {
                        response.sendRedirect("login");
                    }
                    break;

                default:
                    // Chuyển hướng về trang mặc định nếu action không hợp lệ
                    response.sendRedirect(user.isUser() ? "mobile" : "staff");
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Đã có lỗi xảy ra: " + e.getMessage());
            request.getRequestDispatcher("error.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        // Chỉ Staff mới được thực hiện các hành động POST (Thêm, Sửa, Xóa)
        if (user == null || !user.isStaff()) {
            response.sendRedirect("login");
            return;
        }

        String action = request.getParameter("action");

        try {
            // 3. Xử lý các hành động thay đổi dữ liệu
            switch (action) {
                case "add":
                    saveMobile(request, true); // true = thêm mới
                    break;
                case "update":
                    saveMobile(request, false); // false = cập nhật
                    break;
                case "delete":
                    String mobileId = request.getParameter("mobileId");
                    mobileDAO.deleteMobile(mobileId);
                    break;
            }
            // 4. BƯỚC QUAN TRỌNG: Chuyển hướng về trang list của staff
            // Thao tác này sẽ kích hoạt lại doGet, tải lại danh sách mới nhất từ DB
            response.sendRedirect("staff");

        } catch (Exception e) {
            e.printStackTrace();
            // Nếu có lỗi, forward về lại trang staff và hiển thị thông báo
            request.setAttribute("error", "Thao tác thất bại: " + e.getMessage());
            // Cần tải lại danh sách để hiển thị lại bảng
            List<Mobile> mobileList = mobileDAO.getAllMobiles();
            request.setAttribute("mobileList", mobileList);
            request.getRequestDispatcher("staff.jsp").forward(request, response);
        }
    }

    // Hàm hỗ trợ để gộp logic Thêm và Sửa
    private void saveMobile(HttpServletRequest request, boolean isAdd) throws SQLException {
        Mobile m = new Mobile();
        // Chỉ gán ID khi cập nhật, không gán khi thêm mới nếu ID là tự tăng
        m.setMobileId(request.getParameter("mobileId"));
        m.setDescription(request.getParameter("description"));
        m.setName(request.getParameter("name"));
        m.setPrice(Double.parseDouble(request.getParameter("price")));
        m.setQuantity(Integer.parseInt(request.getParameter("quantity")));
        m.setYearOfProduction(Integer.parseInt(request.getParameter("yearOfProduction")));

        // Logic xử lý checkbox "Còn bán" từ staff.jsp
        // Nếu được check, value="false" được gửi đi. Nếu không check, param là null.
        boolean isForSale = "false".equals(request.getParameter("notSale"));
        m.setNotSale(!isForSale); // notSale=true nghĩa là Ngừng Bán, isForSale=true nghĩa là Còn Bán

        if (isAdd) {
            mobileDAO.addMobile(m);
        } else {
            mobileDAO.updateMobile(m);
        }
    }

}
