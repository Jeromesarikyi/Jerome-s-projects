import java.util.Scanner;
public class retail_price_calculator{
    public static double cal_retail(int s ,double m){
        return s+(s*(m/100));
        }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the items wholes price");
        int wholesale = sc.nextInt();
        System.out.println("Enter the items markup percentage");
        double markup_p = sc.nextDouble();
        double retail = cal_retail(wholesale, markup_p);
        System.out.println("the retail pric is " + retail);
    }
}