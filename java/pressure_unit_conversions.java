public class pressure_unit_conversions{
    public static void main (String [] args){
        double kpascals;
        int torr;
        System.out.println("torr" +" Kilopasacal");
        for (int i=1;i<11;i++){
            torr = i;
            kpascals= torr/0.132;
            System.out.printf(" %d\t%.3f%n", torr, kpascals);            
        }
        
    }
}