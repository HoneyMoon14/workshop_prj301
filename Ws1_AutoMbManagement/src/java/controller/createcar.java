package controller;

import dal.CarDAO;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Car;

@WebServlet(name = "MainController", urlPatterns = {"/main"})
public class createcar extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        CarDAO dao = new CarDAO();
        List<Car> listCar = dao.getCarList();
        request.setAttribute("listCar", listCar);
        request.getRequestDispatcher("index.jsp").forward(request, response);

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        CarDAO dao = new CarDAO();
        int carId = Integer.parseInt(request.getParameter("carId"));
        String name = request.getParameter("carName");
        String manu = request.getParameter("manufacturer");
        double price = Double.parseDouble(request.getParameter("price"));
        int year = Integer.parseInt(request.getParameter("releasedYear"));

        Car car = new Car(carId, name, manu, price, year);
        dao.addCar(car);
        response.sendRedirect("main");

    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
