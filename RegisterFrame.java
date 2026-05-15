package Bank_Project;
import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {
	public RegisterFrame() {
        setTitle("Create Account");
        setSize(400, 300); // Slightly larger for better layout
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
     // Main panel with padding
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // spacing
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Fields
        JTextField tfFull = new JTextField(15);
        JTextField tfUser = new JTextField(15);
        JPasswordField tfPass = new JPasswordField(15);

        // Labels
        JLabel lblFull = new JLabel("Full Name:");
        JLabel lblUser = new JLabel("Username:");
        JLabel lblPass = new JLabel("Password:");

        lblFull.setFont(new Font("Arial", Font.BOLD, 14));
        lblUser.setFont(new Font("Arial", Font.BOLD, 14));
        lblPass.setFont(new Font("Arial", Font.BOLD, 14));

        // Add Full Name
        gbc.gridx = 0;
        gbc.gridy = 0;
        mainPanel.add(lblFull, gbc);
        gbc.gridx = 1;
        mainPanel.add(tfFull, gbc);

        // Add Username
        gbc.gridx = 0;
        gbc.gridy = 1;
        mainPanel.add(lblUser, gbc);
        gbc.gridx = 1;
        mainPanel.add(tfUser, gbc);

        // Add Password
        gbc.gridx = 0;
        gbc.gridy = 2;
        mainPanel.add(lblPass, gbc);
        gbc.gridx = 1;
        mainPanel.add(tfPass, gbc);

        // Register Button
        JButton btn = new JButton("Register");
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setBackground(new Color(0, 123, 255));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        mainPanel.add(btn, gbc);

        // Add ActionListener (unchanged functionality)
        btn.addActionListener(e -> {
            String username = tfUser.getText().trim();
            String password = new String(tfPass.getPassword()).trim();
            String fullname = tfFull.getText().trim();

            if (username.isEmpty() || password.isEmpty() || fullname.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Error: All three fields (Username, Password, Full Name) must be provided.",
                        "Missing Information",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (UserDAO.register(username, password, fullname)) {
                JOptionPane.showMessageDialog(this, "Account Created!");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Error: Username already exists!",
                        "Registration Failed",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        add(mainPanel);
        setVisible(true);
    }
}





