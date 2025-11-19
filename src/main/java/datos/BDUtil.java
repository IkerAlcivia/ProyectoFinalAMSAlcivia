/*package datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class BDUtil {
    
   
    private static final String URL = "jdbc:mysql://localhost:3307/control_clientes";
    private static final String USER = "root";
    private static final String PASS = "admin";

    static {
        try {
            Class.forName("com.mysql.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
*/