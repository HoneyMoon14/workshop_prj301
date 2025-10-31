package controller;

import dao.UserDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.User;

@WebServlet(name = "Authentication", urlPatterns = {"/auth", "/login", "/register"})
public class Authentication extends HttpServlet {

    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) {
            action = "login";
        }
        switch (action) {
            case "register":
                request.getRequestDispatcher("register.jsp").forward(request, response);
                break;
            default:
                request.getRequestDispatcher("login.jsp").forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();

        switch (path) {
            case "/login":
                processLogin(request, response);
                break;
            case "/register":
                processRegister(request, response);
                break;
            default:
                response.sendRedirect("login.jsp");
                break;
        }

    }

    private void processLogin(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        try {

            User user = userDAO.login(username, password);
            if (user != null) {
                HttpSession session = request.getSession();
                session.setAttribute("user", user);

                if (user.isStaff()) {
                    response.sendRedirect("mobile?action=list");//Nhân viên quản lí hàng
                } else {
                    response.sendRedirect("mobile?action=search");//khách chỉ được xem hoặc mua
                }
            } else {
                request.setAttribute("error", "Chưa đăng kí hoặc sai tài khoản/mật khẩu");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Đã có lỗi gì đó, đăng nhập lại ");
            request.getRequestDispatcher("login.jsp").forward(request, response);

        }
    }

    private void processRegister(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String fullName = request.getParameter("fullName");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String cfpass = request.getParameter("cfpassword");
        String roleStr = request.getParameter("role");

        //validation
        if (username == null || username.trim().isEmpty()
                || password == null || password.trim().isEmpty()
                || fullName == null || fullName.trim().isEmpty()
                || roleStr == null || roleStr.trim().isEmpty()) {
            request.setAttribute("error", "Vui lòng điền đủ thông tin");
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }
        if (!cfpass.equals(password)) {
            request.setAttribute("error", "Mật khẩu không khớp nhau");
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }
        try {
            int role = Integer.parseInt(roleStr);
            User user = new User(username, password, fullName, role);

            boolean success = userDAO.register(user);
            if (success) {
                request.setAttribute("sucess", "Đăng kí thành công, vui lòng đăng nhập");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "Đăng kí thất bại");
                request.getRequestDispatcher("register.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Đã có lỗi trong quá trình đăng kí ");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }

    }
}
