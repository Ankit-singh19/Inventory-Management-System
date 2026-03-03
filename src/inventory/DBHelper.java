package inventory;

import java.sql.*;

public class DBHelper {

    private static final String URL = "jdbc:mysql://localhost:3306/inventorydatabase";
    private static final String USER = "root"; 
    private static final String PASS = "Ankit@2004"; // change to your password

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            System.out.println("Driver Error: " + e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // INSERT item
    public static void insertItem(Item i, String type) {
        try (Connection con = getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO items (itemId, name, quantity, type) VALUES (?, ?, ?, ?)");

            ps.setInt(1, i.itemId);
            ps.setString(2, i.name);
            ps.setInt(3, i.quantity);
            ps.setString(4, type);

            ps.executeUpdate();
            System.out.println("Item saved to database.");

        } catch (Exception e) {
            System.out.println("Insert Error: " + e);
        }
    }

    // UPDATE QUANTITY
    public static void updateQuantity(int itemId, int qty) {
        try (Connection con = getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE items SET quantity=? WHERE itemId=?");

            ps.setInt(1, qty);
            ps.setInt(2, itemId);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Update Error: " + e);
        }
    }

    // GET item
    public static Item getItem(int itemId) {
        try (Connection con = getConnection()) {

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM items WHERE itemId=?");

            ps.setInt(1, itemId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String name = rs.getString("name");
                int qty = rs.getInt("quantity");
                String type = rs.getString("type");

                if (type.equalsIgnoreCase("Perishable"))
                    return new PerishableItem(name, itemId, qty);
                else
                    return new NonPerishableItem(name, itemId, qty);
            }

        } catch (Exception e) {
            System.out.println("Fetch Error: " + e);
        }
        return null;
    }
}
