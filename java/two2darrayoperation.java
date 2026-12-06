public class two2darrayoperation{
    public static void main(String[] args) {
        int[][] numbers={
            {2,13,23,3},
            {34,33,4,2},
            {2,4,76,8}
        };
        System.out.println("Total of all values is : "+getTotal(numbers));
        System.out.println("The Average of the total of all values is : "+getAverage(numbers));
        System.out.println("Total of all values in row 1 is : "+getRowTotal(numbers, 1));
        System.out.println("Total of all values in column 0 is : "+getColTotal(numbers, 0));
        System.out.println("The highest in row 1 is : "+getHighestInRow(numbers, 1));
        System.out.println("The Lowest in row 1 is : "+getLowestInRow(numbers, 1));
    }
    public static int getTotal(int[][] arr){
        int total = 0;
        for (int row=0;row<arr.length;row++) {
            for (int col = 0; col < arr[row].length; col++) {
                total += arr[row][col];               
            }
        }
    return total;
    }
    public static double getAverage(int[][] arr){
        int count=0;
        for (int row=0;row<arr.length;row++) {
            count += arr.length;
        }
        return getTotal(arr)/count;
    }
    public static int getRowTotal(int[][] arr , int row){
        int total=0;
        for(int col=0;col<arr[row].length;col++){
            total += arr[row][col];
        }
    return total;
    }
    public static int getColTotal(int[][] arr , int col){
        int total=0;
        for(int row=0;row<arr.length;row++){
            if(col<arr[row].length){
                total += arr[row][col];
            }
        }
    return total;
    }
    public static int getHighestInRow(int[][] arr, int row){
        int highest=arr[row][0];
        for (int col = 0; col < arr[row].length; col++) {
            if(arr[row][col]>highest){
                highest=arr[row][col];
            }            
        }
    return highest;
    }
    public static int getLowestInRow(int[][] arr, int row){
        int lowest=arr[row][0];
        for (int col = 0; col < arr[row].length; col++) {
            if(arr[row][col]>lowest){
                lowest=arr[row][col];
            }            
        }
    return lowest;
    }


}