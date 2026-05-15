package Bank_Project;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySQLConnect{
    public static void main(String[] args) {
       String url = "jdbc:mysql://localhost:3306/testdb"; // DB name = testdb –(My DB name :MySQL)
       String user = "root"; // Replace with your MySQL username – (Same)
      String password = "Jeyshree@2005"; // Replace with your MySQL password (pwd :MYmysql@333)

        try {
            // Step 1: Load and register JDBC driver (optional in JDBC 4+)
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Step 2: Create connection
            Connection conn = DriverManager.getConnection(url, user, password);

            System.out.println("✅ Connected to MySQL database successfully!");

            // Step 3: Close the connection
            conn.close();
        } catch (ClassNotFoundException e) {
            System.out.println("⚠ JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("⚠ Database connection failed.");
            e.printStackTrace();
        }
    }
}


	
			