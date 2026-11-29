import java.sql.*;

public class DBConnection {
    public static Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/HariTest";
        String username = "root";
        String password = "your_password";

        return DriverManager.getConnection(url, username, password);
    }
}