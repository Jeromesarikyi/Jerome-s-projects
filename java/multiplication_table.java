import java.util.Scanner;
public class multiplication_table{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a number");
        int num = scan.nextInt();
        System.out.print("Enter a range");
        int ran = scan.nextInt();

        for (int i = 0; i < ran; i++) {
            System.out.println(num +" "+"x " +i +" = "+num*i);            
        }
        scan.close();
    }
}