import javax.swing.JOptionPane;

public class testing_GUI_in_java{
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, "Operation completed");
        JOptionPane.showMessageDialog(null, "Database connection Successful","connected",JOptionPane.ERROR_MESSAGE);
        int choice = JOptionPane.showConfirmDialog(null,"Do you want to connect", JOptionPane.OPTION_TYPE_PROPERTY, JOptionPane.WARNING_MESSAGE);
        if (choice == JOptionPane.YES_OPTION) System.out.println("Connecting..........");
        if (choice == JOptionPane.NO_OPTION) System.out.println("Disconnecting..........");
        if (choice == JOptionPane.CANCEL_OPTION) System.out.println("Disconnecting..........");
        }
}   