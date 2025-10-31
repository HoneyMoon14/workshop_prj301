package controller;

import dal.CarDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Car;

@WebServlet(name = "details", urlPatterns = {"/details"})
public class readcar extends HttpServlet {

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
            request.getRequestDispatcher("detailcar.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("main");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        CarDAO dao = new CarDAO();
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String carName = request.getParameter("carName");
            String manu = request.getParameter("manufacturer");
            Double price = Double.parseDouble(request.getParameter("price"));
            int year = Integer.parseInt(request.getParameter("releasedYear"));

            Car car = new Car(id, carName, manu, price, year);
            dao.updateCar(car);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
