public class stock_commission{
    public static void main(String[] args){
        //variables
        double SP = 21.77;
        int SB = 600;
        double C = .02;
        //logic
        double AP=SP*SB;
        double AC=AP*C;
        double TA=AC+AP;

        //output
        System.out.println("The  amout paid for stock is $"+ AP);
        System.out.println("The amount paid for commission is $"+AC );
        System.out.println("The total amount paid is $"+TA);

    }
}