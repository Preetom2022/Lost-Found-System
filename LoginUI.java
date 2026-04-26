import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginUI extends JFrame {

    public LoginUI() {
        setTitle("University Lost & Found Portal");
        setSize(400, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(18, 18, 18));
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        Font verdanaBold = new Font("Verdana", Font.BOLD, 14);
        Font titleFont = new Font("Verdana", Font.BOLD, 22);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.gridx = 0;

        JLabel title = new JLabel("WELCOME", SwingConstants.CENTER);
        title.setFont(titleFont);
        title.setForeground(new Color(0, 153, 255));
        gbc.gridy = 0;
        mainPanel.add(title, gbc);

        JLabel uLabel = new JLabel("Username");
        uLabel.setForeground(Color.LIGHT_GRAY);
        uLabel.setFont(verdanaBold);
        gbc.gridy = 1;
        mainPanel.add(uLabel, gbc);

        JTextField userField = new JTextField();
        styleTextField(userField);
        gbc.gridy = 2;
        mainPanel.add(userField, gbc);

        JLabel pLabel = new JLabel("Password");
        pLabel.setForeground(Color.LIGHT_GRAY);
        pLabel.setFont(verdanaBold);
        gbc.gridy = 3;
        mainPanel.add(pLabel, gbc);

        JPasswordField passField = new JPasswordField();
        styleTextField(passField);
        gbc.gridy = 4;
        mainPanel.add(passField, gbc);

        JButton loginBtn = new JButton("LOGIN");
        styleButton(loginBtn, new Color(0, 102, 204));
        gbc.gridy = 5;
        mainPanel.add(loginBtn, gbc);

        JButton regBtn = new JButton("REGISTER");
        styleButton(regBtn, new Color(45, 45, 45));
        gbc.gridy = 6;
        mainPanel.add(regBtn, gbc);

        // 🔥 LOGIN ACTION (FIXED)
        loginBtn.addActionListener(e -> {

            String username = userField.getText().trim();
            String password = new String(passField.getPassword()).trim();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
                return;
            }

            if (AuthService.login(username, password)) {
                new DashboardUI().setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials!");
            }
        });

        // 🔥 REGISTER ACTION (FIXED)
        regBtn.addActionListener(e -> {

            String username = userField.getText().trim();
            String password = new String(passField.getPassword()).trim();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
                return;
            }

            boolean success = AuthService.register(username, password);

            if (success) {
                JOptionPane.showMessageDialog(this, "Registration Done!");
                userField.setText("");
                passField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Registration Failed (Maybe user exists)");
            }
        });

        add(mainPanel);
    }

    private void styleTextField(JTextField tf) {
        tf.setBackground(new Color(33, 33, 33));
        tf.setForeground(Color.WHITE);
        tf.setCaretColor(Color.WHITE);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(60, 60, 60), 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        tf.setFont(new Font("Verdana", Font.PLAIN, 14));
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));
        btn.setFont(new Font("Verdana", Font.BOLD, 13));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}