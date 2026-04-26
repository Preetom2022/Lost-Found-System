import javax.swing.JOptionPane;

public class ExecptionHandler {
    public static void handle(Exception e) {
        JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
    }
}