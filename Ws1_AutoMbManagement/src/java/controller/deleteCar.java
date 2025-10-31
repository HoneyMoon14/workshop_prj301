package controller;

import dal.CarDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Car;

@WebServlet(name = "deleteCar", urlPatterns = {"/delete"})
public class deleteCar extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String id_raw = request.getParameter("id");
            int id = Integer.parseInt(id_raw);

            //Lấy thông tin xe theo id
            CarDAO dao = new CarDAO();
            Car car = dao.getCarById(id);
            
            request.setAttribute("car", car);
            request.getRequestDispatcher("deletecar.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("main");
        }
        
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
            String id_raw = request.getParameter("carId");
            int id = Integer.parseInt(id_raw);
            
            CarDAO dao = new CarDAO();
            dao.deleteCar(id);
            response.sendRedirect("main");
            
         
        
    }
    
}
