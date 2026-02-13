import java.util.*;
public class Top06_LargesFindt {
    public static int findLargest (int number []){
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for(int i = 0; i<number.length; i++){
            // compear max vlue array indexs
            if(number[i]>max){
                max = number[i];
            }
            if(number[i]<min){
                min = number[i];
            }
        }
        System.out.println("The minimum value is : " + min);
        return max;

    }

    public static void main (String args []){
        int number [] = {1,2,6,3,9};
        System.out.println(findLargest(number));
    }
}