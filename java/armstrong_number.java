import java.util.Scanner;
public class armstrong_number{
    public static void CheckArmstrong(int n){
        int ognum =n;
        int sum=0;
        while(n>0){
            int di = n%10;
            sum +=(di*di*di);
            n /= 10;
        }
        if( sum == ognum){
            System.out.println(ognum+" is an Armstron number");
        }
        else{
            System.out.println(ognum+" is not a Armstron number");
        }
        
    }
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a value ");
        int num = sc.nextInt();
        CheckArmstrong(num);
        sc.close();
    }
} 