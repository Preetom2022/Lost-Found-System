import javax.swing.*;
import java.awt.*;

public class DashboardUI extends JFrame {

    public DashboardUI() {
        setTitle("Dashboard - University Portal");
        setSize(450, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(18, 18, 18));
        setLayout(new BorderLayout());

        // Top Banner
        JPanel header = new JPanel();
        header.setBackground(new Color(0, 102, 204));

        JLabel title = new JLabel("LOST & FOUND SYSTEM");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Verdana", Font.BOLD, 18));

        header.add(title);
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(header, BorderLayout.NORTH);

        // Button Panel
        JPanel btnPanel = new JPanel(new GridBagLayout());
        btnPanel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 0, 15, 0);
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JButton addBtn = createMenuButton("Report Lost/Found Item");
        JButton viewBtn = createMenuButton("Search Items");
        JButton logoutBtn = createMenuButton("Logout");

        logoutBtn.setBackground(new Color(200, 0, 0));
        logoutBtn.setForeground(Color.WHITE);

        gbc.gridy = 0; btnPanel.add(addBtn, gbc);
        gbc.gridy = 1; btnPanel.add(viewBtn, gbc);
        gbc.gridy = 2; btnPanel.add(logoutBtn, gbc);

        add(btnPanel, BorderLayout.CENTER);

        // BUTTON ACTIONS

        addBtn.addActionListener(e -> {
            new AddItemUI().setVisible(true);
            dispose();
        });

        // 🔥 FIXED HERE (IMPORTANT)
        viewBtn.addActionListener(e -> {
            new ViewItemsUI(this).setVisible(true);  // 👈 pass dashboard reference
            this.setVisible(false);                  // hide dashboard (DON'T close)
        });

        logoutBtn.addActionListener(e -> {
            new LoginUI().setVisible(true);
            dispose();
        });
    }

    private JButton createMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(300, 60));
        btn.setFont(new Font("Verdana", Font.BOLD, 14));
        btn.setBackground(new Color(33, 33, 33));
        btn.setForeground(new Color(200, 200, 200));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(new Color(60, 60, 60), 1));
        return btn;
    }
}