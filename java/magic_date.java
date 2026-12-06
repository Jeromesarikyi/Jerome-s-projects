import java.util.Scanner;
public class magic_date{
    public static void main(String[] args) {
        //variables
        int D,M,Y;
        Scanner scan = new Scanner(System.in);
        //input
        System.err.println("Enter dat , month and year in numer form. \n ALL should be only 2 numbers.");
        System.out.println("Enter an day");
        D = scan.nextInt();
        System.out.println("Enter an month");
        M = scan.nextInt();
        System.out.println("Enter an year");
        Y = scan.nextInt();
        //logic
        if(D*M==Y){
            System.out.println("The date is a magic date");
        }
        else
            System.out.println("The date is not magic");
        scan.close();
    }
}