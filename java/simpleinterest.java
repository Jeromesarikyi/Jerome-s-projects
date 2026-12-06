import java.util.Scanner;
public class simpleinterest{
    public void print(Object s){
        System.out.println(s);
    }
    public static void main(String[] args){
        //variables
        double P;
        float R;
        int T;
        final int div =100;
        double I;

        //inputnthe data
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the principal");
        P=input.nextDouble();
        System.out.println("Enter the rate");
        R=input.nextFloat();
        System.out.println("How long will you pay the loan");
        T=input.nextInt();
        //cal the S.interest
        I=(P*R*T)/div;
        //output simple interest
        System.out.println("the interest is " + I);

    }
}