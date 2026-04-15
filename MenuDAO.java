import java.sql.*;

public class MenuDAO {

    public void addItem(String name, double price) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO menu(name, price) VALUES(?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setDouble(2, price);

            ps.executeUpdate();

            System.out.println("✅ Item Added Successfully!");

        } catch (Exception e) {
            System.out.println("❌ Error: " + e);
        }
    }

    public void viewMenu() {
        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM menu");

            System.out.println("\n---- MENU ----");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | ₹" +
                        rs.getDouble("price")
                );
            }

        } catch (Exception e) {
            System.out.println("❌ Error: " + e);
        }
    }
}