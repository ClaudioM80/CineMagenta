package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://127.0.0.1:3306/Cine_DB?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";        // cambia si usas otro usuario
    private static final String PASSWORD = "12345678"; // pon aquí tu clave real de MySQL

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver no encontrado: " + e.getMessage());
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {
        try (Connection c = getConnection()) {
            System.out.println("✅ Conexión exitosa a Cine_DB");
        } catch (SQLException ex) {
            System.err.println("❌ Error de conexión: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
