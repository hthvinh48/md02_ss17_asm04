import Service.ProductMaintenanceService;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    public static void main(String[] args) throws SQLException {
        try {
            ProductMaintenanceService service = new ProductMaintenanceService();

            System.out.println("==================================================================");
            System.out.println("          BẢO TRÌ & ĐIỀU CHỈNH DỮ LIỆU KHO - RIKKEI SHOP          ");
            System.out.println("==================================================================");

            // Thử nghiệm nghiệp vụ 1: Tăng giá 10% cho danh mục LAPTOP có số lượng tồn <= 5
            service.adjustPriceByCategory("Laptop", 10.0, 5);

            System.out.println("------------------------------------------------------------------");

            // Thử nghiệm nghiệp vụ 2: Xóa các sản phẩm ngừng kinh doanh
            service.removeDiscontinuedProducts();
            System.out.println("==================================================================");
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
