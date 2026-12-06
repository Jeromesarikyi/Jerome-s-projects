import java.util.Scanner;
public class bank_charges{
    public static void main(String[] args){
        //variables
        int charges=10,checks;
        Scanner scan = new Scanner(System.in);
        //input
        System.out.println("Enter the number of checks written ");
        checks = scan.nextInt();
        //logic 
        if(checks<20){
            charges+=.1*checks;}
        else if (checks >20 && checks <40){
            charges+=.08*checks;}
        else if (checks >39 && checks <60){
            charges+=.06*checks;}
        else if (checks >60){
            charges+=.04*checks;}
        else{
            System.out.println("Invalid input. Please enter a valid number of checks.");
        }
        //output
        System.out.println("The total bank charges are $"+charges);
        scan.close();
        
    }
}