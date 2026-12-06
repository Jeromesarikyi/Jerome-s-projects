import java.util.Random;
public class dice_game{
    public static void main( String [] args){
        Random random = new Random();
        int compwin=0, userwin=0;
        for (int i = 0; i < 10; i++) {
            int comp_dice=random.nextInt(6)+1;
            int user_dice=random.nextInt(6)+1; 

            if(comp_dice>user_dice) {
                System.out.println("User: "+user_dice +"\n"+" Copmuter:"+comp_dice);                
                compwin++;
                System.out.println("Computer wins");}
            if(comp_dice<user_dice) {
                System.out.println("User: "+user_dice +"\n"+" Copmuter:"+comp_dice);
                userwin++;
                System.out.println("User wins");}
            if(comp_dice==user_dice) {
                System.out.println("Its a Draw");
            }
            System.out.println("\n");          
        }
        System.out.println("The Grand Total");
        if(compwin>userwin)System.out.println("Computer wins");
        if(compwin<userwin)System.out.println("User wins");

    }
}