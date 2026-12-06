import java.util.Scanner;
public class odd_number{
    public static void main(String[] args){
        //variables
        int num;
        Scanner scan = new Scanner(System.in);
        //input
        System.out.println("Enter a number");
        num = scan.nextInt();
        if(num%2==0){
            System.out.println("The number is even");
        }
        else{
            System.out.println("The number is odd");
        }
        scan.close();
    }
}