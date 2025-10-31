package dal;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBContext {
    protected Connection c;

    public DBContext() {
        try {
            String url = "jdbc:sqlserver://localhost:1433;databaseName=Car_List;encrypt=true;trustServerCertificate=true";
            String user = "sa";
            String pass = "12345";
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            c = DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void closeConnection() {
        try {
            if (c != null && !c.isClosed()) {
                c.close();
                System.out.println("Closed successfully!!");
            }
        } catch (Exception e) {
            System.out.println("Error!");
        }
    }

    public static void main(String[] args) {
        DBContext dbc = new DBContext();
    }
}
