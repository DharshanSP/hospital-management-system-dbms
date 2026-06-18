package Hospital.Management.System;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class conn {

    private static final String URL;
    private static final String USER;
    private static final String PASSWORD;

    static {
        Properties props = new Properties();
        try (InputStream in = conn.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in != null) {
                props.load(in);
            } else {
                props.setProperty("db.url", "jdbc:mysql://localhost:3306/HospitalManagementSystem");
                props.setProperty("db.user", "root");
                props.setProperty("db.password", "Bhaskii26@");
            }
        } catch (Exception e) {
            props.setProperty("db.url", "jdbc:mysql://localhost:3306/HospitalManagementSystem");
            props.setProperty("db.user", "root");
            props.setProperty("db.password", "Bhaskii26@");
        }
        URL = props.getProperty("db.url");
        USER = props.getProperty("db.user");
        PASSWORD = props.getProperty("db.password");
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
