package examenfinal;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author carloslara
 */
public class SqlConnection {
    private static Connection conn;
    private static final String URL = "jdbc:mysql://localhost:3306/final?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "428003";

    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                // Registrar el driver (opcional en versiones modernas de JDBC)
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection(URL, USER, PASS);
                System.out.println("Conexión exitosa");
            }
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
        return conn;
    }
}
