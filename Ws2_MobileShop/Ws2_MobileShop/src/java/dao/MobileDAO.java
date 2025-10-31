package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Mobile;
import utils.DBConnect;

public class MobileDAO extends DBConnect {

    public List<Mobile> getAllMobiles() {
        String Get_Mobile_List = "Select *from Mobiles";
        List<Mobile> listMobile = new ArrayList<>();
        try ( Connection c = getConnection();  PreparedStatement stm = c.prepareStatement(Get_Mobile_List);  ResultSet rs = stm.executeQuery();) {

            while (rs.next()) {
                Mobile m = new Mobile(
                        rs.getString("mobileId"),
                        rs.getString("description"),
                        rs.getDouble("price"),
                        rs.getString("name"),
                        rs.getInt("yearOfProduction"),
                        rs.getInt("quantity"),
                        rs.getBoolean("notSale"));

                listMobile.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return listMobile;
    }

    public Mobile getMobileById(String mobileId) throws SQLException {
        String sql = "select *from Mobiles where mobileId=?";
        try ( Connection c = getConnection();  PreparedStatement stm = c.prepareStatement(sql);) {
            stm.setString(1, mobileId);
            try ( ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    Mobile mobile = new Mobile(rs.getString("mobileId"),
                            rs.getString("description"),
                            rs.getDouble("price"),
                            rs.getString("name"),
                            rs.getInt("yearOfProduction"),
                            rs.getInt("quantity"),
                            rs.getBoolean("notSale"));
                    return mobile;
                }
            }
        }
        return null;
    }

    public List<Mobile> getMobileInRange(double min, double max) throws SQLException {
        List<Mobile> mobiles = new ArrayList<>();
        String sql = "Select *FROM Mobiles WHERE price BETWEEN ? AND ? AND notSale = 0 ORDER BY price";
        try ( Connection c = getConnection();  PreparedStatement stm = c.prepareStatement(sql);) {
            stm.setDouble(1, min);
            stm.setDouble(2, max);
            try ( ResultSet rs = stm.executeQuery()) {
                while (rs.next()) {
                    Mobile mobile = new Mobile(rs.getString("mobileId"),
                            rs.getString("description"),
                            rs.getDouble("price"),
                            rs.getString("name"),
                            rs.getInt("yearOfProduction"),
                            rs.getInt("quantity"),
                            rs.getBoolean("notSale"));
                    mobiles.add(mobile);
                }

            }
            return mobiles;
        }

    }

    public boolean deleteMobile(String id) throws SQLException {
        String sql = "delete from Mobiles where mobileId=?";
        try ( Connection c = new DBConnect().getConnection();  PreparedStatement stm = c.prepareStatement(sql)) {
            stm.setString(1, id);
            return stm.executeUpdate() > 0;
        }
    }

    public boolean updateMobile(Mobile m) throws SQLException {
        String sql = "update Mobiles set description = ?, price = ?, name = ?, yearOfProduction = ?, quantity = ?, notSale = ? WHERE mobileId = ? ";
        try ( Connection c = new DBConnect().getConnection();  PreparedStatement stm = c.prepareStatement(sql)) {
            stm.setString(1, m.getDescription());
            stm.setDouble(2, m.getPrice());
            stm.setString(3, m.getName());
            stm.setInt(4, m.getYearOfProduction());
            stm.setInt(5, m.getQuantity());
            stm.setBoolean(6, m.isNotSale());
            stm.setString(7, m.getMobileId());
            
            return stm.executeUpdate() > 0;
        }
    }

    public boolean addMobile(Mobile m) throws SQLException {
        String sql = "INSERT INTO Mobiles (mobileId, description, price, name, yearOfProduction, quantity, notSale) VALUES (?,?,?,?,?,?,?)";
        try ( Connection c = new DBConnect().getConnection();  PreparedStatement stm = c.prepareStatement(sql)) {
            stm.setString(1, m.getMobileId());
            stm.setString(2, m.getDescription());
            stm.setDouble(3, m.getPrice());
            stm.setString(4, m.getName());
            stm.setInt(5, m.getYearOfProduction());
            stm.setInt(6, m.getQuantity());
            stm.setBoolean(7, m.isNotSale());
            return stm.executeUpdate() > 0;
        }

    }
    
    // Staff tìm kiếm theo từ khóa (ID hoặc tên, chứa keyword)
    public List<Mobile> searchByKeyword(String keyword) throws SQLException {
        List<Mobile> mobiles = new ArrayList<>();
        String sql = "SELECT * FROM Mobiles WHERE mobileId LIKE ? OR name LIKE ? ORDER BY name";
        try ( Connection c = new DBConnect().getConnection();  PreparedStatement stm = c.prepareStatement(sql)) {
            String key = "%" + keyword + "%";
            stm.setString(1, key);
            stm.setString(2, key);
            try ( ResultSet rs = stm.executeQuery()) {
                while (rs.next()) {
                    Mobile mobile = new Mobile(rs.getString("mobileId"),
                            rs.getString("description"),
                            rs.getDouble("price"),
                            rs.getString("name"),
                            rs.getInt("yearOfProduction"),
                            rs.getInt("quantity"),
                            rs.getBoolean("notSale"));
                    mobiles.add(mobile);
                }
            }
        }
        return mobiles;
    }

    // Trừ tồn kho khi thanh toán; chỉ trừ khi còn bán và đủ số lượng
    public boolean reduceStock(String mobileId, int quantity) throws SQLException {
        String sql = "UPDATE Mobiles SET quantity = quantity - ? WHERE mobileId = ? AND notSale = 0 AND quantity >= ?";
        try ( Connection c = new DBConnect().getConnection();  PreparedStatement stm = c.prepareStatement(sql)) {
            stm.setInt(1, quantity);
            stm.setString(2, mobileId);
            stm.setInt(3, quantity);
            return stm.executeUpdate() > 0;
        }
    }
     }
