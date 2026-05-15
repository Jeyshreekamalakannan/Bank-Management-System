package Bank_Project;

public class TestConnection {
    public static void main(String[] args) {

        try {
            if (DBConnection.getConnection() != null) {
                System.out.println("✅ DB Connected Successfully!");
            } else {
                System.out.println("❌ Connection Failed!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


