//import java.util.Scanner;
public class test1{
    static void print(Object s){
        System.out.print(s);
    }
    public static void main(String[] args){
        /*String name;
        int age;
        double annualPay;

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter your name :");
        name = scan.nextLine();
        System.out.println("Enter your age :");
        age = scan.nextInt();
        System.out.println("Enter your annual pay :");
        annualPay = scan.nextDouble();

        print("my name is "+ name + " my age is "+age  +"\n and i hope to earn $"+annualPay+" per year");
        
       int age = 20;
       boolean isAdult =(age>=18);
       print(isAdult +"\n");
       String[] vowels ={"A","E","I","O","U"};
        for(int i=0;i<6;i++){
            for(int j=0;j<i;j++){
                print(vowels[j]);
            }
            print("\n");
        }
        */
       int x=2;
       int y=x++;
       print(y + "\n");
       
       for(int i=0;i<10;i++){
           print(i +"\t\t" +i*i+ "\n");
       }

    }
}