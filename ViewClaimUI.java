import javax.swing.*;
import java.awt.*;

public class ViewClaimUI extends JFrame {
    public ViewClaimUI() {
        setTitle("Claim List");
        setSize(400, 400);
        setLocationRelativeTo(null);
        DefaultListModel<String> m = new DefaultListModel<>();
        for (String line : FileManager.read("claims.txt")) m.addElement(line.replace("|", " - "));
        JList<String> list = new JList<>(m);
        list.setFont(new Font("Verdana", Font.PLAIN, 12));
        add(new JScrollPane(list));
    }
}