import java.util.Scanner;
public class kinetic_Energy_calculation{
    public static void main (String [] args){
        int choice;
        int mass;
            double velcocity,energy;
            Scanner sc = new Scanner(System.in);
        do{
            System.out.println("Enter mass");
            mass = sc.nextInt();
            System.out.println("Enter velocity");
            velcocity = sc.nextDouble();
            //logic
            energy= .5*mass*velcocity*velcocity;
            //output
            System.out.println("The Kinet Energy is "+energy+"J");
            System.out.println("woud you like to try again (1 = yes , 0 = no)");
            choice =sc.nextInt();
        } while (choice == 1);
        System.out.println("Bye");
    }
}

