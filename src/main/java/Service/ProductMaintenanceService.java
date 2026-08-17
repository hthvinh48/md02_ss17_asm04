package Service;
import util.ConnectionDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ProductMaintenanceService {
    public int adjustPriceByCategory(String category, double percentageIncrease, int maxStockThreshold) throws SQLException {
        String updateProductsSQL =
                "UPDATE products SET price = price * (1 + ? / 100.0) WHERE category = ? AND stock_quantity <= ?";
        int rowsAffected;

        try (
                Connection connection = ConnectionDB.getConnection();
                PreparedStatement updateProductsStmt = connection.prepareStatement(updateProductsSQL)
        ) {
            updateProductsStmt.setDouble(1, percentageIncrease);
            updateProductsStmt.setString(2, category);
            updateProductsStmt.setInt(3, maxStockThreshold);
            rowsAffected = updateProductsStmt.executeUpdate();
        }

        if (rowsAffected == 0) {
            System.out.println("[CẬP NHẬT GIÁ] Không có sản phẩm nào thỏa mãn điều kiện.");
        } else {
            System.out.println("[CẬP NHẬT GIÁ] Đã điều chỉnh tăng " + percentageIncrease + "% " +
                    "cho " + rowsAffected + " sản phẩm thuộc danh mục [" + category + "].");
        }

        return rowsAffected;
    }

    public int removeDiscontinuedProducts() throws SQLException {
        String deleteProductsSQL = "DELETE FROM products WHERE status = 'DISCONTINUED' AND stock_quantity = 0";
        int rowsAffected;

        try (
                Connection connection = ConnectionDB.getConnection();
                PreparedStatement deleteProductsStmt = connection.prepareStatement(deleteProductsSQL)
        ) {
            rowsAffected = deleteProductsStmt.executeUpdate();
        }

        if (rowsAffected == 0) {
            System.out.println("[XÓA SẢN PHẨM] Không có sản phẩm nào ngừng kinh doanh và hết hàng.");
        } else {
            System.out.println("[XÓA SẢN PHẨM] Đã dọn dẹp " + rowsAffected +
                    " sản phẩm ngừng kinh doanh và hết hàng khỏi CSDL.");
        }

        return rowsAffected;
    }
}
