import java.util.Scanner;
public class kinetic_energy{
    public static double kineticEnergy(double m , double v){
        double ke =.5*m*v*v;
        return ke;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the mass: ");
        double mass = sc.nextDouble();
        System.out.println("Enter the velocity: ");
        double velocity = sc.nextDouble();

        double KE=kineticEnergy(mass, velocity);

        System.out.printf("The Kinetic energy of the object is %.2f joules" ,KE);

    } 
}