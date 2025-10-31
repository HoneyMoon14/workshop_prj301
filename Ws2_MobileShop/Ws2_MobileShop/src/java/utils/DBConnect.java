package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DBConnect {
     protected Connection c;

    private String hostname, port, database, user, pass;

    public DBConnect() {
        this.hostname = "localhost";
        this.port = "1433";
        this.database = "MobileShop";
        this.user = "sa";
        this.pass = "12345";
    }

    public Connection getConnection() {
        try {
            String driver = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
            Class.forName(driver);

            String url = "jdbc:sqlserver://" + hostname + ":" + port + ";databaseName=" + database + ";encrypt=false"+";user=" + user + ";password=" + pass + ";";
            c = DriverManager.getConnection(url);
            return c;
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(DBConnect.class.getName()).log(Level.SEVERE, null, ex);
        }
        return c;
    }

    public static void main(String[] args) {
        DBConnect dbc = new DBConnect();
        try {
            Connection c = dbc.getConnection();
            if (c != null) {
                System.out.println("✅ Kết nối thành công!");
            } else {
                System.out.println("❌ Kết nối thất bại!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
