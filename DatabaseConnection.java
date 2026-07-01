import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;

public abstract class DatabaseConnection {
    // อ่านค่าจาก environment variable ก่อน ถ้าไม่มีค่อยใช้ค่า default สำหรับ dev
    private static final String URL = getEnv("DB_URL", "jdbc:postgresql://localhost:5433/librarydb");
    private static final String USER = getEnv("DB_USER", "libraryuser");
    private static final String PASSWORD = getEnv("DB_PASSWORD", "librarypass");

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private static String getEnv(String key, String defaultValue) {
        String value = System.getenv(key);
        return (value != null && !value.isBlank()) ? value : defaultValue;
    }
}
