package Bank_Project;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame{
	public LoginFrame() {
        setTitle("Banking System Login");
        setSize(500, 350);
        setLayout(null);

        JPanel left = new JPanel();
        left.setBackground(new Color(0, 102, 204));
        left.setBounds(0, 0, 180, 350);

        JLabel lbl = new JLabel("<html><center>BANK<br>LOGIN</center></html>");
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Arial", Font.BOLD, 22));
        left.add(lbl);
        add(left);

        JLabel title = new JLabel("Welcome to Banking System");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBounds(200, 20, 300, 30);
        add(title);

        JLabel lblRole = new JLabel("Role:");
        lblRole.setBounds(210, 70, 120, 25);
        add(lblRole);

        JComboBox<String> cbRole = new JComboBox<>(new String[]{"User", "Manager"});
        cbRole.setBounds(300, 70, 150, 25);
        add(cbRole);

        JLabel lblUser = new JLabel("Username:");
        lblUser.setBounds(210, 120, 120, 25);
        add(lblUser);

        JTextField tfUser = new JTextField();
        tfUser.setBounds(300, 120, 150, 25);
        add(tfUser);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(210, 160, 120, 25);
        add(lblPass);

        JPasswordField tfPass = new JPasswordField();
        tfPass.setBounds(300, 160, 150, 25);
        add(tfPass);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(300, 210, 150, 30);
        btnLogin.setBackground(new Color(0, 102, 204));
        btnLogin.setForeground(Color.WHITE);
        add(btnLogin);

        JButton btnReg = new JButton("Register User");
        btnReg.setBounds(300, 255, 150, 30);
        add(btnReg);

        // Login button action
        btnLogin.addActionListener(e -> {
            String u = tfUser.getText();
            String p = new String(tfPass.getPassword());

            if (cbRole.getSelectedItem().equals("User")) {
                int id = UserDAO.login(u, p);
                if (id != -1) {
                    JOptionPane.showMessageDialog(this, "User Login Successful!");
                    new DashboardFrame(id).setVisible(true);
                    dispose();
                } else JOptionPane.showMessageDialog(this, "Invalid User Login!");
            } else {
                int id = ManagerDAO.login(u, p);
                if (id != -1) {
                    JOptionPane.showMessageDialog(this, "Manager Login Successful!");
                    new ManagerDashboard().setVisible(true);
                    dispose();
                } else JOptionPane.showMessageDialog(this, "Invalid Manager Login!");
            }
        });

        // Register button action
        btnReg.addActionListener(e -> new RegisterFrame().setVisible(true));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
    }
}

        



