package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        // Create connection object
        Connection con = null;

        try {

            // Message for debugging
            System.out.println("Loading MySQL Driver...");

            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            System.out.println("Driver Loaded Successfully");

            // Connect to MySQL database
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/ipl_db?useSSL=false&serverTimezone=UTC",
                    "root",
                    "admin@570" // Replace if your password is different
            );

            System.out.println("Database Connected Successfully");

        } catch (Exception e) {

            System.out.println("DATABASE CONNECTION FAILED");

            // Print exact error
            e.printStackTrace();
        }

        return con;
    }
}