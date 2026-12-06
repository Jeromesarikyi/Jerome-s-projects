import java.util.Scanner;

public class MainClass {
    public static void main(String[] args) {
        System.out.println("hello world");

        Scanner scan = new Scanner(System.in);
        System.out.println("Please enter your name:   ");

        String name = scan.nextLine();
        System.out.println("hello " + name);

        scan.close();
    }
}