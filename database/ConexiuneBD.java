package database;
import java.sql.*;

public class ConexiuneBD {

    // Folosim un bloc static care rulează O SINGURĂ DATĂ când clasa e încărcată
    static {
        try {
            System.out.println("🔧 Incarc driver-ul STATIC...");
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println(" Driver incarcat STATIC cu succes!");
        } catch (ClassNotFoundException e) {
            System.out.println(" NU POT incarca driver-ul nici macar static!");
            e.printStackTrace();
        }
    }

    private static final String URL = "jdbc:mysql://localhost:3307/proiectcriminalistica?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        System.out.println("🔍 Incerc conexiunea...");
        Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
        System.out.println("✅ Conexiune reusita!");
        return conn;
    }
}