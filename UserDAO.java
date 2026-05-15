package Bank_Project;
import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class UserDAO {
	public static List<String> getAllUsers() {
	    List<String> list = new ArrayList<>();

	    String sql = "SELECT username, balance FROM users";

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {

	        while (rs.next()) {
	            String username = rs.getString("username");
	            double balance = rs.getDouble("balance");
	            list.add(username + " - Balance: $" + balance);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
	
	public static boolean isUserExists(String username) {
	    String sql = "SELECT COUNT(*) FROM users WHERE username=?";
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setString(1, username);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            return rs.getInt(1) > 0;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return false;
	}



	public static void updateBalanceByUsername(String username, double newBalance) {
	    String sql = "UPDATE users SET balance = ? WHERE username = ?";

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setDouble(1, newBalance);
	        ps.setString(2, username);
	        ps.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	public static void deleteUserByUsername(String username) {
	    String sql = "DELETE FROM users WHERE username = ?";

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setString(1, username);
	        ps.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	public static void depositToUser(String username, double amount) {
	    String sql = "UPDATE users SET balance = balance + ? WHERE username = ?";

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setDouble(1, amount);
	        ps.setString(2, username);
	        ps.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	public static int getTotalUsers() {
	    String sql = "SELECT COUNT(*) AS total FROM users";

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {

	        if (rs.next()) return rs.getInt("total");

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return 0;
	}

	public static double getTotalBalance() {
	    String sql = "SELECT SUM(balance) AS total FROM users";

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {

	        if (rs.next()) return rs.getDouble("total");

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return 0;
	}

	// Register a new user
    public static boolean register(String username, String password, String fullname) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO users(username, password, fullname, balance) VALUES(?, ?, ?, 0)"
            );
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, fullname);
            return ps.executeUpdate() == 1;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }


    // User login
    public static int login(String username, String password) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "SELECT id FROM users WHERE username=? AND password=?"
            );
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("id");
        } catch (Exception e) { e.printStackTrace(); }
        return -1;
    }

    // Get current balance
    public static double getBalance(int userId) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "SELECT balance FROM users WHERE id=?"
            );
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble("balance");
        } catch (Exception e) { e.printStackTrace(); }
        return 0;
    }

    // Update balance
    public static void updateBalance(int userId, double amount) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE users SET balance=? WHERE id=?"
            );
            ps.setDouble(1, amount);
            ps.setInt(2, userId);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }



}


