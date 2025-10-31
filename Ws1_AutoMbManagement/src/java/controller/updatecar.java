package controller;

import dal.CarDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Car;

@WebServlet(name = "editcar", urlPatterns = {"/edit"})
public class updatecar extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        CarDAO dao = new CarDAO();
        int id = Integer.parseInt(request.getParameter("carId"));

        Car car = dao.getCarById(id);
        request.setAttribute("car", car);
        request.getRequestDispatcher("updatecar.jsp").forward(request, response);

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("carId"));
        String carName = request.getParameter("carName");
        String manu = request.getParameter("manufacturer");
        Double price = Double.parseDouble(request.getParameter("price"));
        int year = Integer.parseInt(request.getParameter("releasedYear"));

        CarDAO dao = new CarDAO();
        Car car = new Car(id, carName, manu, price, year);
        dao.updateCar(car);
        response.sendRedirect("main");

    }
}
