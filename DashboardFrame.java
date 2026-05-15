package Bank_Project;
import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame{
	public DashboardFrame(int userId) {
		setTitle("User Dashboard - Bank Management System");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel with BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        add(mainPanel);

        // Header
        JLabel header = new JLabel("Welcome to Your Bank Dashboard", JLabel.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(header, BorderLayout.NORTH);

        // Center panel with buttons using GridLayout
        JPanel buttonPanel = new JPanel(new GridLayout(2, 3, 15, 15));
        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        // Buttons with colors
        JButton btnBalance = new JButton("View Balance");
        btnBalance.setBackground(new Color(135, 206, 250)); // Light Blue
        JButton btnDeposit = new JButton("Deposit");
        btnDeposit.setBackground(new Color(144, 238, 144)); // Light Green
        JButton btnWithdraw = new JButton("Withdraw");
        btnWithdraw.setBackground(new Color(255, 160, 122)); // Light Salmon
        JButton btnTransactions = new JButton("Transaction History");
        btnTransactions.setBackground(new Color(255, 228, 181)); // Light Orange
        JButton btnLogout = new JButton("Logout");
        btnLogout.setBackground(new Color(255, 99, 71)); // Tomato

        buttonPanel.add(btnBalance);
        buttonPanel.add(btnDeposit);
        buttonPanel.add(btnWithdraw);
        buttonPanel.add(btnTransactions);
        buttonPanel.add(btnLogout);

        // Button Actions

        // 1️⃣ View Balance
        btnBalance.addActionListener(e -> {
            double bal = UserDAO.getBalance(userId);
            JOptionPane.showMessageDialog(this, "Your Current Balance: $" + bal);
        });

        // 2️⃣ Deposit
        btnDeposit.addActionListener(e -> {
            String amountStr = JOptionPane.showInputDialog("Enter Deposit Amount:");
            if (amountStr != null) {
                try {
                    double amt = Double.parseDouble(amountStr);
                    double bal = UserDAO.getBalance(userId) + amt;
                    UserDAO.updateBalance(userId, bal);
                    TransactionDAO.addTransaction(userId, "DEPOSIT", amt);
                    JOptionPane.showMessageDialog(this, "Amount Deposited Successfully!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid Amount Entered!");
                }
            }
        });

        // 3️⃣ Withdraw
        btnWithdraw.addActionListener(e -> {
            String amountStr = JOptionPane.showInputDialog("Enter Withdraw Amount:");
            if (amountStr != null) {
                try {
                    double amt = Double.parseDouble(amountStr);
                    double bal = UserDAO.getBalance(userId);
                    if (amt <= bal) {
                        UserDAO.updateBalance(userId, bal - amt);
                        TransactionDAO.addTransaction(userId, "WITHDRAW", amt);
                        JOptionPane.showMessageDialog(this, "Amount Withdrawn Successfully!");
                    } else {
                        JOptionPane.showMessageDialog(this, "Insufficient Balance!");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid Amount Entered!");
                }
            }
        });

        // 4️⃣ Transaction History
        btnTransactions.addActionListener(e -> {
            java.util.List<String> transactions = TransactionDAO.getTransactions(userId);
            JTextArea ta = new JTextArea();
            for (String t : transactions) ta.append(t + "\n");
            ta.setEditable(false);
            JOptionPane.showMessageDialog(this, new JScrollPane(ta), "Transaction History",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        // 5️⃣ Logout
        btnLogout.addActionListener(e -> {
            this.dispose();
            new LoginFrame().setVisible(true);
        });

        setVisible(true);
    }
}

