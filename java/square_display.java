import java.util.Scanner;
public class square_display{
    public static void main(String[] args){
        //variables
        int num;
        Scanner scan = new Scanner(System.in);
        //input
        do{
        System.out.println("Enter a number not greater than 15");
        num = scan.nextInt();
        }while(num>15);
        for(int i=1;i<=num;i++){
            for(int j=1;j<=num;j++){
                System.out.print("X");
            }
            System.out.println();
        }
        scan.close();
    }
}