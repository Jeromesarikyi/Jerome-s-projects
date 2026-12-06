import java.util.Scanner;
public class simpleinterest1{
    static void print1(Object s){
        System.out.println(s);
    }
    public static void main(String[] args){
        //variables
        double P;
        float R;
        int T;
        final int div = 100;
        double I;
        
        //input
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the principal");
        P=scan.nextDouble();
        System.out.println("Enter the rate");
        R=scan.nextFloat();
        System.out.println("How long will you pay the loan");
        T=scan.nextInt();

        // process
        I= (P * R * T)/div;

        //output
        System.out.println("the interest is " + I);
        print1("the interest is " + I);
        scan.close();
    }
}