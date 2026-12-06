import java.util.Scanner;
public class cupstoouncess{
    public static double getcups(Scanner Scan){
        double cups;
        System.out.println("Enter the number of cups: ");
        cups = Scan.nextInt();
        return cups;
    }
    public static double cupstoOunces(double cups){
        double ounces;
        ounces = cups * 8;
        return ounces;
    }
    public static void displayresult(double num1 , double num2){
        System.out.println(num1 + " cups is equal to " + num2 + " ounces");
    }

public static void main(String[] args){
    Scanner Scan = new Scanner(System.in);
    double cups = getcups(Scan);
    double ounces = cupstoOunces(cups);
    displayresult(cups,ounces);
}
}