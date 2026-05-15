package Bank_Project;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

public class ManagerDashboard extends JFrame {
    public ManagerDashboard() {
        setTitle("Manager Dashboard - Bank Management System");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        add(mainPanel);

        // Header
        JLabel header = new JLabel("Bank Manager Control Panel", JLabel.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 22));
        mainPanel.add(header, BorderLayout.NORTH);

        // Button Panel
        JPanel btnPanel = new JPanel(new GridLayout(3, 3, 15, 15)); // ❗ Fixed: must have 7 buttons → adjust grid
        mainPanel.add(btnPanel, BorderLayout.CENTER);

        // Buttons
        JButton btnViewUsers = new JButton("View All Users");
        btnViewUsers.setBackground(new Color(135, 206, 250));
        JButton btnViewTrans = new JButton("View User Transactions");
        btnViewTrans.setBackground(new Color(144, 238, 144));
        JButton btnResetBalance = new JButton("Reset User Balance");
        btnResetBalance.setBackground(new Color(255, 160, 122));
        JButton btnDeleteUser = new JButton("Delete User");
        btnDeleteUser.setBackground(new Color(255, 228, 181));
        JButton btnDepositUser = new JButton("Deposit to User");
        btnDepositUser.setBackground(new Color(221, 160, 221));
        JButton btnStats = new JButton("System Statistics");
        btnStats.setBackground(new Color(255, 99, 71));
        JButton btnLogout = new JButton("Logout");
        btnLogout.setBackground(new Color(192, 192, 192));

        btnPanel.add(btnViewUsers);
        btnPanel.add(btnViewTrans);
        btnPanel.add(btnResetBalance);
        btnPanel.add(btnDeleteUser);
        btnPanel.add(btnDepositUser);
        btnPanel.add(btnStats);
        btnPanel.add(btnLogout);

        // 1️⃣ View All Users
        btnViewUsers.addActionListener(e -> {
            java.util.List<String> users = UserDAO.getAllUsers();
            JTextArea ta = new JTextArea();
            for (String u : users) ta.append(u + "\n");
            ta.setEditable(false);
            JOptionPane.showMessageDialog(this, new JScrollPane(ta), "All Users",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        // 2️⃣ View Transactions

        // Action listener
        btnViewTrans.addActionListener(e -> {
            try {
                // Ask manager to enter the user ID
                String userIdStr = JOptionPane.showInputDialog(this, "Enter User ID:");
                if (userIdStr == null || userIdStr.trim().isEmpty()) return;

                int userId = Integer.parseInt(userIdStr);

                // Retrieve transactions for this user
                ArrayList<String> transactions = TransactionDAO.getTransactions(userId);

                if (transactions.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            this,
                            "No transactions found for user ID: " + userId,
                            "User Transactions",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                    return;
                }

                // Display transactions in a scrollable text area
                JTextArea ta = new JTextArea();
                ta.setFont(new Font("Monospaced", Font.PLAIN, 14));
                ta.setEditable(false);
                for (String t : transactions) {
                    ta.append(t + "\n");
                }

                JScrollPane scrollPane = new JScrollPane(ta);
                scrollPane.setPreferredSize(new Dimension(500, 300));

                JOptionPane.showMessageDialog(
                        this,
                        scrollPane,
                        "Transactions for User ID: " + userId,
                        JOptionPane.INFORMATION_MESSAGE
                );

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Invalid User ID entered!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(
                        this,
                        "Error retrieving transactions from database!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });
     // // 3️⃣ Reset Balance
        btnResetBalance.addActionListener(e -> {
            String username = JOptionPane.showInputDialog(this, "Enter username to reset balance:");
            if (username == null || username.trim().isEmpty()) return;

            if (!UserDAO.isUserExists(username)) {
                JOptionPane.showMessageDialog(this,
                        "User '" + username + "' not found!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                UserDAO.updateBalanceByUsername(username, 0);
                JOptionPane.showMessageDialog(this,
                        "Balance for '" + username + "' has been reset to 0.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this,
                        "Error resetting balance for user '" + username + "'.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });


     // 4️⃣ Delete User
        btnDeleteUser.addActionListener(e -> {
            String username = JOptionPane.showInputDialog(this, "Enter username to delete:");
            if (username != null && !username.trim().isEmpty()) {
                if (UserDAO.isUserExists(username)) {
                    UserDAO.deleteUserByUsername(username);
                    JOptionPane.showMessageDialog(this,
                            "User '" + username + "' deleted successfully!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this,
                            "User '" + username + "' not found!",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // 5️⃣ Deposit to User
        btnDepositUser.addActionListener(e -> {
            String username = JOptionPane.showInputDialog(this, "Enter username:");
            if (username == null || username.trim().isEmpty()) return;

            if (!UserDAO.isUserExists(username)) {
                JOptionPane.showMessageDialog(this,
                        "User '" + username + "' not found!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            String amountStr = JOptionPane.showInputDialog(this, "Enter deposit amount:");
            if (amountStr != null) {
                try {
                    double amt = Double.parseDouble(amountStr);
                    if (amt <= 0) {
                        JOptionPane.showMessageDialog(this,
                                "Deposit amount must be greater than 0!",
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    UserDAO.depositToUser(username, amt);
                    JOptionPane.showMessageDialog(this,
                            "Deposited $" + amt + " to '" + username + "' successfully!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this,
                            "Invalid amount entered!",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });


        // 6️⃣ System Statistics
        btnStats.addActionListener(e -> {
            int totalUsers = UserDAO.getTotalUsers();
            double totalBalance = UserDAO.getTotalBalance();
            JOptionPane.showMessageDialog(this,
                    "Total Users: " + totalUsers + "\nTotal Balance: $" + totalBalance,
                    "System Statistics",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        // 7️⃣ Logout
        btnLogout.addActionListener(e -> {
            this.dispose();
            new LoginFrame().setVisible(true);
        });

        
        setVisible(true);
    }
}


