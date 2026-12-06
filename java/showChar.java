import java.util.Scanner;
public class showChar{
    public static void showchar(String s , int p){
        if(s!=null && p<s.length() && p>=0){
            char ch = s.charAt(p);
            System.out.println("character at "+p +" is "+ch);
        }
        else{
            System.out.println("invalid input. try again");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a word");
        String word = sc.nextLine();
        System.out.println("Enter the postion you would like to find");
        int pos = sc.nextInt();
        showchar(word,pos);
    }    
}