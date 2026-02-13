public class KadansAlgorithm {

    public static void printSubArraysSum(int number []){
        int cs = 0;
        int maxSum = Integer.MIN_VALUE;
        int chek = 0;

        for(int i = 0; i<number.length; i++){
            cs = cs + number[i];
            if(cs<0){
                cs = 0;
            }
            if(maxSum<cs){
                maxSum = cs;
                
            }
        }
        System.out.println("cs "+ cs);
        System.out.println("maxSum " + maxSum);
        // System.out.println("chek " + chek);
        
    }
    public static void main (String args []){
        int number []  = {-2,-3,4,-1,-2,1,5,-3};
        printSubArraysSum(number);

    }
}