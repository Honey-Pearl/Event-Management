package loginandsignup;

import java.sql.Connection;
import java.sql.DriverManager;

public class MYSQLConnector {

    public static Connection connect() {
        Connection con = null;
        try {
            // JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Change this to match your database
            String url = "jdbc:mysql://localhost:3306/event_booking";
            String user = "root";    //  username
            String pass = "";        // password

            con = DriverManager.getConnection(url, user, pass);
            System.out.println("Connected to Database!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return con;
    }
}
