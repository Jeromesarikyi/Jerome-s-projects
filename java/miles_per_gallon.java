import java.util.Scanner;
public class miles_per_gallon{
    public static void main(String[] args){
        //variables
        double gas;
        int MD;
        Scanner scan = new Scanner(System.in);
        //input
        System.out.println("Enter the amount of gas used in gallons");
        gas=scan.nextDouble();
        System.out.println("How many miles have you driven ");
        MD = scan.nextInt();
        //logic
        double MPG = MD/gas;
        //output
        System.out.print("Your car's MPG is " +MPG);
        scan.close();
    }
}