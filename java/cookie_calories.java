import java.util.Scanner;
public class cookie_calories{
    public static void main(String[] args) {
        int E;
        int C;
        Scanner scan = new Scanner(System.in);
        System.out.println("How many cookies did you eat ?");
        E = scan.nextInt();
        C= E*(300/(40/10));
        System.out.println("You consumed "+ C +" calories");

    }} 
