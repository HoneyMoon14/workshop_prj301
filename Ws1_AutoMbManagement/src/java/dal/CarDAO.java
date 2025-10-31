package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Car;

public class CarDAO extends DBContext {

    private final String GET_CAR_SQL = "Select *from Cars";
    private final String GET_CAR_ById = "Select *from Cars where CarID=? ";
    private final String ADD_CAR = "INSERT INTO [dbo].[Cars]\n"
            + "           ([CarID]\n"
            + "           ,[CarName]\n"
            + "           ,[Manufacturer]\n"
            + "           ,[Price]\n"
            + "           ,[ReleasedYear])\n"
            + "     VALUES(?,?,?,?,?)";
    private final String UPDATE_CAR_BY_ID = "UPDATE [dbo].[Cars]\n"
            + "      set [CarName] = ?\n"
            + "      ,[Manufacturer] = ?\n"
            + "      ,[Price] = ?\n"
            + "      ,[ReleasedYear] = ?\n"
            + " WHERE CarID=?";
    private final String DELETE_CAR_BY_ID = "DELETE FROM [dbo].[Cars] WHERE carID=?";

    public void updateCar(Car car) {
        try {
            PreparedStatement stm = c.prepareStatement(UPDATE_CAR_BY_ID);
            stm.setString(1, car.getCarName());
            stm.setString(2, car.getManufacturer());
            stm.setDouble(3, car.getPrice());
            stm.setInt(4, car.getReleasedYear());
            stm.setInt(5, car.getCarId());

            stm.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public Car getCarById(int id) {
        try {
            PreparedStatement stm = c.prepareStatement(GET_CAR_ById);
            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                Car car = new Car(
                        rs.getInt("CarID"),
                        rs.getString("CarName"),
                        rs.getString("Manufacturer"),
                        rs.getDouble("Price"),
                        rs.getInt("ReleasedYear"));
                return car;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;

    }

    public List<Car> getCarList() {
        List<Car> listCar = new ArrayList<>();
        try {
            PreparedStatement stm = c.prepareStatement(GET_CAR_SQL);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                Car car = new Car(rs.getInt("CarID"),
                        rs.getString("CarName"),
                        rs.getString("Manufacturer"),
                        rs.getDouble("Price"),
                        rs.getInt("ReleasedYear"));
                listCar.add(car);
            }
        } catch (Exception e) {
            return null;
        }
        return listCar;
    }

    public void addCar(Car car) {
        List<Car> listCar = new ArrayList<>();
        try {
            PreparedStatement stm = c.prepareStatement(ADD_CAR);
            stm.setInt(1, car.getCarId());
            stm.setString(2, car.getCarName());
            stm.setString(3, car.getManufacturer());
            stm.setDouble(4, car.getPrice());
            stm.setInt(5, car.getReleasedYear());

            int row = stm.executeUpdate();
            System.out.println("Inserted row;" + row);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteCar(int carId) {
        List<Car> listCar = new ArrayList<>();
        try {
            PreparedStatement s = c.prepareStatement(DELETE_CAR_BY_ID);
            s.setInt(1, carId);
            s.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
