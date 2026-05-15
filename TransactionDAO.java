package Bank_Project;
import java.sql.*;
import java.util.ArrayList;

public class TransactionDAO {
	 // Add a transaction
    public static void addTransaction(int userId, String type, double amount) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO transactions(user_id, type, amount) VALUES(?, ?, ?)"
            );
            ps.setInt(1, userId);
            ps.setString(2, type);
            ps.setDouble(3, amount);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    // Retrieve all transactions for a user
    public static ArrayList<String> getTransactions(int userId) {
        ArrayList<String> list = new ArrayList<>();

        String sql = "SELECT type, amount,date FROM transactions WHERE user_id=? ORDER BY `date` DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Timestamp date = rs.getTimestamp("date");   // FIX
                String type = rs.getString("type");
                double amount = rs.getDouble("amount");

                list.add(date + " - " + type + " - ₹" + amount);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}

	
	


