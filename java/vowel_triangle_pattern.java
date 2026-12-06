public class vowel_triangle_pattern{
    public static void main (String[] args){
        String[] vowel = {"A","E","I","O","U"};
        for (int i=0;i<6;i++){
            for (int j=0;j<i;j++){
                System.out.print(vowel[j]);
            }
            System.out.print("\n");
        }
    }
}