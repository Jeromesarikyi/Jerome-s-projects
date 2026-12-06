import javax.swing.JOptionPane;
public class cupconvertor{
    public static double get_cups(){
        String input = JOptionPane.showInputDialog("This program converts measurements\n"+
        "Incups to fluid ounces.For your\n"+
        "reference the formula is:\n"+
        "   1cup = * fluid ounces \n"+
        "Enter the number of cups:");
        double numcups = Double.parseDouble(input);
        return numcups;
    }
    public static double cupsToOunces(double n){
        return n*8.0;
    }
    public static void displayresult(double c , double o){
        JOptionPane.showMessageDialog(null,c + " cups equals "+o+" fluid ounces.");
    }
    public static void main(String[] args) {
        double c = get_cups();
        double o = cupsToOunces(c);
        displayresult(c, o);
        System.exit(0);
    }
}