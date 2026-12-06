import java.util.Scanner;
public class BeautyPageant{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int numcontestant =5;
        final int numjudges = 3;
        double[][] scores = new double[numcontestant][numjudges];
        double[] contestanttotal = new double[numcontestant];
        double overalltotal = 0.0;
        
        for (int i = 0; i<numcontestant; i++){
            System.out.println("Enter the Scores of Contestant "+(i+1));
            double ctotal=0.0;
            for(int j =0;j<numjudges; j++){
                System.out.print("Judge"+(j+1)+":");
                scores[i][j]= sc.nextDouble();
                ctotal+=scores[i][j];   
            }
            contestanttotal[i]= ctotal;
            overalltotal+=ctotal;
        }
        System.out.println("Results");
        System.err.println("Contestant \t   Score");
        for (int i = 0; i<numcontestant; i++){
            System.out.println("Contestant "+(i+1)+": \t "+(contestanttotal[i]));
        }
        System.out.println("The average score of the their five scores is "+(overalltotal/numcontestant));
    }
}