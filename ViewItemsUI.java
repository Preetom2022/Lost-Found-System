import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;

public class ViewItemsUI extends JFrame {

    private JFrame dashboard; // 👈 Dashboard reference

    public ViewItemsUI(JFrame dashboard) {
        this.dashboard = dashboard;

        setTitle("Search & Claim Items");
        setSize(500, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(18, 18, 18));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel header = new JLabel("AVAILABLE ITEMS", SwingConstants.CENTER);
        header.setFont(new Font("Verdana", Font.BOLD, 18));
        header.setForeground(new Color(0, 153, 255));
        header.setBorder(new EmptyBorder(0, 0, 20, 0));
        mainPanel.add(header, BorderLayout.NORTH);

        ArrayList<Item> allItems = ItemService.getAllItems();
        ArrayList<Item> displayList = new ArrayList<>();
        DefaultListModel<String> model = new DefaultListModel<>();

        for (Item i : allItems) {
            if (!i.isClaimed()) {
                displayList.add(i);
                model.addElement(i.getName() + " [" + i.getStatus() + "]");
            }
        }

        JList<String> itemList = new JList<>(model);
        itemList.setFont(new Font("Verdana", Font.PLAIN, 14));
        itemList.setBackground(new Color(30, 30, 30));
        itemList.setForeground(new Color(220, 220, 220));
        itemList.setSelectionBackground(new Color(0, 102, 204));
        itemList.setSelectionForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(itemList);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // --- CLAIM BUTTON ---
        JButton claimBtn = new JButton("VERIFY & CLAIM ITEM");
        styleButton(claimBtn);

        claimBtn.addActionListener(e -> {
            int selectedIdx = itemList.getSelectedIndex();

            if (selectedIdx == -1) {
                JOptionPane.showMessageDialog(this, "Select an item first!");
                return;
            }

            Item selectedItem = displayList.get(selectedIdx);

            String proof = JOptionPane.showInputDialog(this,
                    "Enter description (Color, Brand etc.) to verify ownership:");

            if (proof != null) {
                if (proof.trim().equalsIgnoreCase(selectedItem.getDescription().trim())) {

                    selectedItem.setClaimed(true);
                    FileManager.overwriteItems(allItems);

                    FileManager.write("claims.txt",
                            selectedItem.getName() + "|Verified Owner|" + proof.trim());

                    JOptionPane.showMessageDialog(this, "Item Claimed Successfully!");

                    dispose();
                    new ViewItemsUI(dashboard).setVisible(true); // refresh
                } else {
                    JOptionPane.showMessageDialog(this, "Wrong description!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // --- BACK BUTTON (FIXED) ---
        JButton backBtn = new JButton("← Back to Dashboard");
        styleButton(backBtn);
        backBtn.setBackground(new Color(45, 45, 45));

        backBtn.addActionListener(e -> {
            this.dispose();              // close current window
            dashboard.setVisible(true);  // show dashboard again 👈 FIX
        });

        JPanel btnPanel = new JPanel(new GridLayout(2, 1, 0, 10));
        btnPanel.setOpaque(false);
        btnPanel.setBorder(new EmptyBorder(20, 0, 0, 0));
        btnPanel.add(claimBtn);
        btnPanel.add(backBtn);

        mainPanel.add(btnPanel, BorderLayout.SOUTH);
        add(mainPanel);
    }

    private void styleButton(JButton btn) {
        btn.setFont(new Font("Verdana", Font.BOLD, 14));
        btn.setBackground(new Color(0, 153, 255));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));
    }
}