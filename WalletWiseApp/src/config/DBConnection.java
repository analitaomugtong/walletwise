package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String PROD_URL =
            "jdbc:mysql://localhost:3306/walletwise";

    private static final String TEST_URL =
            "jdbc:mysql://localhost:3306/walletwise_test";

    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection getConnection() throws SQLException {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        String env = System.getProperty("env");

        String url = "test".equals(env) ? TEST_URL : PROD_URL;

        return DriverManager.getConnection(url, USER, PASS);
    }
}
