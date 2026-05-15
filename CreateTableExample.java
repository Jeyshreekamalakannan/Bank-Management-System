package Bank_Project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTableExample {
	public static void main(String[] args) {
	        // MySQL connection variables
	        String url = "jdbc:mysql://localhost:3306/MySQL"; // Replace with your DB name
	        String user = "root";                              // Replace with your MySQL username
	        String password = "Jeyshree@2005";                 // Replace with your MySQL password

	        // SQL query to create the 'users' table
	        String createTableSQL = "CREATE TABLE IF NOT EXISTS users (" +
	                "id INT PRIMARY KEY AUTO_INCREMENT, " +
	                "name VARCHAR(100) NOT NULL, " +
	                "email VARCHAR(100) NOT NULL UNIQUE" +
	                ")";

	        try {
	            // Load JDBC driver (optional for JDBC 4+)
	            Class.forName("com.mysql.cj.jdbc.Driver");

	            // Connect to MySQL
	            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/MySQL","root","Jeyshree@2005");
	            System.out.println("✅ Connected to the database!");
	            // Create a statement and execute SQL
	            Statement stmt = conn.createStatement();
	            stmt.execute(createTableSQL);
	            System.out.println("✅ Table 'users' created successfully!");

	            // Close resources
	            stmt.close();
	            conn.close();
	        } catch (ClassNotFoundException e) {
	            System.out.println("⚠ JDBC Driver not found.");
	            e.printStackTrace();
	        } catch (SQLException e) {
	            System.out.println("⚠ SQL error occurred.");
	            e.printStackTrace();
	        }
	    }
	}
/*package Bank_Project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTableExample {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/testdb"; // your DB
        String user = "root";
        String password = "Jeyshree@2005"; // same password

        String createTableSQL = "CREATE TABLE IF NOT EXISTS users (" +
                "id INT PRIMARY KEY AUTO_INCREMENT, " +
                "name VARCHAR(100) NOT NULL, " +
                "email VARCHAR(100) NOT NULL UNIQUE" +
                ")";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connected to the database!");

            Statement stmt = conn.createStatement();
            stmt.execute(createTableSQL);

            System.out.println("✅ Table 'users' created successfully!");

            stmt.close();
            conn.close();

        } catch (ClassNotFoundException e) {
            System.out.println("⚠ JDBC Driver not found.");
            e.printStackTrace();

        } catch (SQLException e) {
            System.out.println("⚠ SQL error occurred.");
            e.printStackTrace();
        }
    }
}*/
	





