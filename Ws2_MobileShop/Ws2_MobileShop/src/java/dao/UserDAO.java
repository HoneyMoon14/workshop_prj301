package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import model.User;
import utils.DBConnect;

public class UserDAO {

    public User login(String username, String password) {
        String sql = "select *from Users where username=? and password=?";
        DBConnect dbc = new DBConnect();
        try ( Connection connection = dbc.getConnection();  PreparedStatement stm = connection.prepareStatement(sql);) {
            stm.setString(1, username);
            stm.setString(2, password);
            try ( ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    User user = new User();
                    user.setUsername(rs.getString("username"));
                    user.setPassword(rs.getString("password"));
                    user.setFullName(rs.getString("fullname"));
                    user.setRole(rs.getInt("role"));
                    return user;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean register(User user) {
        String sql = "Insert into Users(username,password,fullName,role) values(?,?,?,?)";

        try ( Connection c = new DBConnect().getConnection();  PreparedStatement stm = c.prepareStatement(sql)) {
            stm.setString(1, user.getUsername());
            stm.setString(2, user.getPassword());
            stm.setString(3, user.getFullName());
            stm.setInt(4, user.getRole());

            return stm.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
