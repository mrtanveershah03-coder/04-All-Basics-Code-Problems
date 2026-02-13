import java.util.*;
public class Pair03 {
    // public static void pairOfArray (int number []){
    //     for(int i = 0; i<number.length-1; i++){
    //         for(int j = i+1; j<number.length-1; j++){
    //             System.out.print("[" + number[i] + "," + number[j] + " ]" );
    //         }
    //         System.out.println();
    //     }
    // }

    public static void printSubArray (int number []){
        for(int i = 0; i<=number.length; i++){
            //this our start
            int start = i;
            // calculate max sum 
            int max = Integer.MIN_VALUE;
            int min = Integer.MAX_VALUE;

            for(int j = i; j<=number.length; j++){
                // this our end
                int end = j;

                int sum = 0;
                // print sub array                
                for(int k = start; k<end; k++){
                    System.out.print(number[k] + " ");
                    sum = sum + number[k];
                }
                System.out.println();

                // System.out.println("sum is : " + sum);
                if(sum>max){
                    max = sum;
                }
                if(sum<min){
                    min = sum;
                }

            }
            System.out.println();
            System.out.println("Max sum is : "+ max);
            System.out.println("Min sum is : "+ min);
        }
    }

    public static void main (String args []){
        int number [] = {1,-2,6,-1,3};
        // pairOfArray(number);
        printSubArray(number);
    }
}