import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AddItemUI extends JFrame {

    public AddItemUI() {
        setTitle("Report Lost/Found Item");
        setSize(450, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(18, 18, 18));
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBorder(new EmptyBorder(30, 40, 30, 40));

        Font labelFont = new Font("Verdana", Font.BOLD, 13);
        Color accentColor = new Color(0, 153, 255);
        Color textColor = new Color(220, 220, 220);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 0, 8, 0);
        gbc.gridx = 0;

        // Title
        JLabel title = new JLabel("ITEM DETAILS", SwingConstants.CENTER);
        title.setFont(new Font("Verdana", Font.BOLD, 20));
        title.setForeground(accentColor);
        gbc.gridy = 0; gbc.insets = new Insets(0, 0, 25, 0);
        mainPanel.add(title, gbc);

        gbc.insets = new Insets(8, 0, 5, 0);

        // Name
        JLabel nameLabel = new JLabel("Item Name");
        nameLabel.setForeground(textColor);
        nameLabel.setFont(labelFont);
        gbc.gridy = 1; mainPanel.add(nameLabel, gbc);

        JTextField nameField = new JTextField();
        styleTextField(nameField);
        gbc.gridy = 2; mainPanel.add(nameField, gbc);

        // Description
        JLabel descLabel = new JLabel("Description (Color, Brand, ID etc.)");
        descLabel.setForeground(textColor);
        descLabel.setFont(labelFont);
        gbc.gridy = 3; mainPanel.add(descLabel, gbc);

        JTextField descField = new JTextField();
        styleTextField(descField);
        gbc.gridy = 4; mainPanel.add(descField, gbc);

        // Status
        JLabel statusLabel = new JLabel("Report Type");
        statusLabel.setForeground(textColor);
        statusLabel.setFont(labelFont);
        gbc.gridy = 5; mainPanel.add(statusLabel, gbc);

        String[] options = {"Lost", "Found"};
        JComboBox<String> statusCombo = new JComboBox<>(options);
        statusCombo.setBackground(new Color(33, 33, 33));
        statusCombo.setForeground(Color.WHITE);
        statusCombo.setFont(new Font("Verdana", Font.PLAIN, 14));
        statusCombo.setBorder(BorderFactory.createLineBorder(new Color(60, 60, 60)));
        gbc.gridy = 6; mainPanel.add(statusCombo, gbc);

        // Submit Button
        JButton saveBtn = new JButton("SUBMIT REPORT");
        styleButton(saveBtn);

        gbc.gridy = 7; gbc.insets = new Insets(35, 0, 10, 0);
        mainPanel.add(saveBtn, gbc);

        // 🔥 BACK BUTTON (SAME STYLE AS SUBMIT)
        JButton backBtn = new JButton("← Back to Dashboard");
        styleButton(backBtn);

        gbc.gridy = 8; gbc.insets = new Insets(10, 0, 0, 0);
        mainPanel.add(backBtn, gbc);

        // Actions
        saveBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String desc = descField.getText().trim();
            String status = (String) statusCombo.getSelectedItem();

            if (!name.isEmpty() && !desc.isEmpty()) {
                ItemService.addItem(name, desc, status);
                JOptionPane.showMessageDialog(this, "Item Report Saved Successfully!");

                new DashboardUI().setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Please fill in all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backBtn.addActionListener(e -> {
            new DashboardUI().setVisible(true);
            dispose();
        });

        add(mainPanel);
    }

    // 🔧 Button Style (shared)
    private void styleButton(JButton btn) {
        btn.setFont(new Font("Verdana", Font.BOLD, 14));
        btn.setBackground(new Color(0, 153, 255));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // Input Field Style
    private void styleTextField(JTextField tf) {
        tf.setBackground(new Color(33, 33, 33));
        tf.setForeground(Color.WHITE);
        tf.setCaretColor(Color.WHITE);
        tf.setFont(new Font("Verdana", Font.PLAIN, 14));
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(60, 60, 60), 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
    }
}