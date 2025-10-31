//package Filter;
//
//import java.io.IOException;
//import javax.servlet.Filter;
//import javax.servlet.FilterChain;
//import javax.servlet.ServletException;
//import javax.servlet.ServletRequest;
//import javax.servlet.ServletResponse;
//import javax.servlet.annotation.WebFilter;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
//import model.User;
//
//@WebFilter(filterName = "AuthorizationFilter", urlPatterns = {"/*"})
//public class AuthorizationFilter implements Filter {
//
//    public void doFilter(ServletRequest request, ServletResponse response,
//            FilterChain chain)
//            throws IOException, ServletException {
//        HttpServletRequest httpRequest = (HttpServletRequest) request;
//        HttpServletResponse httpResponse = (HttpServletResponse) response;
//        HttpSession session = httpRequest.getSession(false);
//
//        if (session == null) {
//            httpResponse.sendRedirect((httpRequest.getContextPath()+ "/auth?action=login"));
//            return;
//        }
//        User user = (User) session.getAttribute("user");
//        if (user == null) {
//            httpResponse.sendRedirect(httpRequest.getContextPath() + "/auth?action=login");
//            return;
//        }
//        String requestURI = httpRequest.getRequestURI();
//        String contextPath = httpRequest.getContextPath();
//        String path = requestURI.substring(contextPath.length());
//        String action = httpRequest.getParameter("action");
//
//        //Kiểm tra sự cho phép 
//        if (isStaffAction(path, action)&&!user.isStaff()) {
//            httpResponse.sendRedirect(contextPath + "/mobile?action=search");
//            return;
//        }
//        if(isUserAction(path, action)&&!user.isUser()){
//            httpResponse.sendRedirect(contextPath + "/mobile?action=list");
//            return;
//        }
//        httpRequest.setAttribute("currentUser", user);
//        chain.doFilter(request, response);
//    }
//
//    private boolean isStaffAction(String path, String action) {
//        if (!path.equals("/mobile") && !path.equals("/cart")) {
//            return false;
//        }
//        //Staff only action
//        return "list".equals(action)
//                || "add".equals(action)
//                || "edit".equals(action)
//                || "delete".equals(action)
//                || (action != null && action.contains("search") && action.contains("keyword"));
//    }
//
//    private boolean isUserAction(String path, String action) {
//        if (!path.equals("/mobile") && !path.equals("/cart")) {
//            return false;
//        }
//        //Staff only action
//        return "search".equals(action)
//                || "add".equals(action)
//                || "update".equals(action)
//                || "remove".equals(action)
//                || "".equals(action);
//    }
//}
