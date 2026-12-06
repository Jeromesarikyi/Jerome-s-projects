import java.util.Random;
import java.util.Scanner;
public class lotteryApplication{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int[] lotteryNumbers= new int[5];
        int[] usernumbers = new int[5];
        for(int i=0; i<lotteryNumbers.length;i++){
            lotteryNumbers[i]=rand.nextInt(9)+1;
        }
        System.out.println("Enter your NUmbers");
        for(int j=0;j<usernumbers.length;j++){
            System.out.print("Enter " +(j+1)+":");
            usernumbers[j]=sc.nextInt();
        }
        int correctprediction=0;
        System.out.println("Here are todays numbers");
        for(int q=0;q<usernumbers.length;q++){
            System.out.print(lotteryNumbers[q]+" ");
        }
        System.out.println("\nHere are your numbers");
        for(int q=0;q<usernumbers.length;q++){
            System.out.print(usernumbers[q]+ " ");
        }
        for(int k=0;k<usernumbers.length;k++){
            if(usernumbers[k]==lotteryNumbers[k]){
                correctprediction++;
            }
        }
        System.out.println("\n"+correctprediction+" numbers matched");
        if (correctprediction== 5){
            System.out.println("You are the grand prize winner");
        }
        sc.close();
    }
}