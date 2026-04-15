import java.sql.*;

public class OrderDAO {

    public void placeOrder(String itemName, int quantity, double price) {
        try {
            Connection con = DBConnection.getConnection();

            double total = quantity * price;

            String query = "INSERT INTO orders(item_name, quantity, total_price) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, itemName);
            ps.setInt(2, quantity);
            ps.setDouble(3, total);

            ps.executeUpdate();

            System.out.println("✅ Order Placed! Total = ₹" + total);

        } catch (Exception e) {
            System.out.println("❌ Error: " + e);
        }
    }
}
