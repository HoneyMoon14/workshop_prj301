package controller;

import dao.MobileDAO;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.User;

@WebServlet(name = "CartController", urlPatterns = {"/cart"})
public class CartController extends HttpServlet {

    private MobileDAO mobileDao = new MobileDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        //Check user
        if (user == null || !user.isUser()) {
            response.sendRedirect("login");
            return;
        }
        String action = request.getParameter("action");
        if (action == null) {
            action = "view";//mặc định hành động là xem giỏ hàng
        }
        if (action.equals("view")) {
            request.getRequestDispatcher("viewCart.jsp").forward(request, response);
        }

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null || !user.isUser()) {
            response.sendRedirect("login");
            return;
        }
        Map<String, Integer> cart = (Map<String, Integer>) session.getAttribute("cart");
        if (cart == null) {
            cart = new HashMap<>();
        }
        String action = request.getParameter("action");
        String mobileId = request.getParameter("mobileId");

        try {
            if (action != null) {
                switch (action) {
                    case "add":
                        int quantity = 1;
                        if (cart.containsKey(mobileId)) {
                            quantity = cart.get(mobileId) + 1;
                        }
                        cart.put(mobileId, quantity);
                        session.setAttribute("sucess_msg", "Đã thêm vào giỏ hàng thành công");
                        break;
                    case "update":
                        int newQuantity = Integer.parseInt(request.getParameter("quantity"));
                        if (newQuantity > 0) {
                            cart.put(mobileId, newQuantity);
                        } else {
                            cart.remove(mobileId);  // If quantity is 0 or less, remove the item
                        }
                        break;
                    case "remove":
                        cart.remove(mobileId);
                        break;
                    case "checkout":
                        boolean allOk = true;
                        if (cart.isEmpty()) {
                            session.setAttribute("error_msg", "Giỏ hàng trống.");
                            break;
                        }
                        for (Map.Entry<String, Integer> e : cart.entrySet()) {
                            String id = e.getKey();
                            int qty = e.getValue();
                            if (qty <= 0) {
                                continue;
                            }
                            try {
                                boolean ok = mobileDao.reduceStock(id, qty);
                                if (!ok) {
                                    allOk = false;
                                    break;
                                }
                            } catch (Exception ex) {
                                allOk = false;
                                break;
                            }
                        }
                        if (allOk) {
                            cart.clear();
                            session.setAttribute("sucess_msg", "Thanh toán thành công. Cảm ơn bạn!");
                        } else {
                            session.setAttribute("error_msg", "Thanh toán thất bại. Sản phẩm hết hàng hoặc không còn bán.");
                        }
                        break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.setAttribute("cart", cart);
            //Chuyển hướng người dùng
            if ("add".equals(action)) {
                response.sendRedirect("mobile?action=search");
            } else if ("checkout".equals(action)) {
                response.sendRedirect("mobile?action=search");
            } else {
                response.sendRedirect("cart?action=view");
            }
        }
    }

}
