package E_learning.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dbconfig {

    private static Connection conn;
    public static Connection getInstance() {
        return conn;
    }  // Replace with your DB password

//    public static Connection init() {
//        if(conn == null) {
//            try {
//                Class.forName("org.postgresql.Driver");
//            } catch (Exception e) {
//                throw new RuntimeException("PostgresSQL Driver not found", e);
//            }
//            final String URL = "jdbc:postgresql://localhost:5432/E_learning";
//            final String USER = "postgres";  // Replace with your DB user
//            final String PASSWORD = "qwer";
//
//            try {
//                conn = DriverManager.getConnection(URL,USER, PASSWORD);
//                System.out.print("Connect Successfully");
//
//            }catch (SQLException e) {
//                throw  new RuntimeException("Fail to connect: " + e.getMessage());
//            }
//
//        }
//
//        return null;
//    }


    public static Connection init() {
        try {
            String url = "jdbc:postgresql://localhost:5432/E_learning";
            String user = "postgres";
            String password = "qwer";

            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }

    public static void closeConnection(Connection conn) {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
