import java.util.*;
public class Top12subArraySum {
    public static void subArraySum (int number []){
        int curSum = 0;
        int maxSum = Integer.MIN_VALUE;
        
        for(int i = 0; i<number.length; i++){
            curSum = curSum + number[i];

            if(curSum>0){
                curSum = 0;
            }


            if(maxSum>curSum){
                maxSum = curSum;
            } 
        }

        System.out.println(curSum);
        System.out.println(maxSum);

    }

    public static void main (String args []){
        int number [] = {-2,-3,4,-1,-2,1,5,-3};
        subArraySum(number);
    }
}