import java.util.Scanner;
public class ingredient_adjuster{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num1;
        System.out.println("How many cookies do you want to make : ");
        num1 = scan.nextInt();

        double R = num1 / 48;

        System.out.println("The raio of the ingredients");
        System.out.println(1.5*R + " cups of sugar");
        System.out.println(1*R + " cups of butter");
        System.out.println(2.75*R + " cups of flour");
        System.out.println(R);

        scan.close();
    }
}