import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnectionTest {
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/rikkei_erp_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "123456";

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("  KIỂM TRA KẾT NỐI POSTGRESQL - RIKKEI ERP DB");
        System.out.println("==================================================");

        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASSWORD)) {
            System.out.println("[THÀNH CÔNG] Kết nối CSDL PostgreSQL thành công!");
            System.out.println("==================================================");

            DatabaseMetaData metaData = connection.getMetaData();

            System.out.println("--------------------------------------------------");
            System.out.println("Tên hệ quản trị CSDL : " + metaData.getDatabaseProductName());
            System.out.println("Phiên bản CSDL : " + connection.getMetaData().getDatabaseProductVersion());
            System.out.println("Tên JDBC Driver  : " + connection.getMetaData().getDriverName());
            System.out.println("Phiên bản Driver  : " + connection.getMetaData().getDriverVersion());
            System.out.println("--------------------------------------------------");
        } catch (SQLException e) {
            System.out.println("Database connection failed");
            System.out.println("Code error: " + e.getSQLState());

            if (e.getSQLState().equals("28P01")) {
                System.out.println("Nguyên nhân: Sai username hoặc password.");
            } else if (e.getSQLState().equals("3D000")) {
                System.out.println("Nguyên nhân: Database không tồn tại.");
            } else if (e.getSQLState().startsWith("08")) {
                System.out.println("Nguyên nhân: Không thể kết nối tới PostgreSQL server.");
            } else {
                System.out.println("Nguyên nhân: Lỗi SQL không xác định.");
            }
        } finally {
            System.out.println("==================================================");
            System.out.println("KẾT THÚC KIỂM TRA");
            System.out.println("==================================================");
        }
    }
}
