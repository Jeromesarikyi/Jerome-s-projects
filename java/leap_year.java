import java.util.Scanner;
public class leap_year{
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int year,leap;
      System.out.println("Enter the year ");
      year = sc.nextInt();
      //logic
      if(year%4==0 && year%400!=0){
        System.out.println("The year is a leap year");
      }
      else{
            System.out.println("The year is not a leap year");
        }

    }
}