import java.util.Scanner;
public class distance_traveled{
    public static void main(String[] args){
        int hour,mph;
        Scanner scan = new Scanner(System.in);
        do { 
            System.out.println("Enter the speed of vehicle");
            mph = scan.nextInt();
            System.out.println("Enter the number of hours");
            hour = scan.nextInt();
        } while (hour<0 && mph<0);
        System.out.println("hour" +"  "+"distance travelled");  
        for (int i = 0; i < hour; i++) {
            System.out.println(i+1 +"     "+mph*(i+1));            
        }
        scan.close();
    }
}