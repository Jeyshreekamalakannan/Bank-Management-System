package Bank_Project;
import java.sql.*;
public class DBConnection {
	 private static final String URL = "jdbc:mysql://localhost:3306/bankdb";
	    private static final String USER = "root";
	    private static final String  PASS = "Jeyshree@2005";

	    // Returns a connection object to MySQL
	    public static Connection getConnection() throws SQLException {
	        return DriverManager.getConnection(URL, USER, PASS);
	    }
	}


