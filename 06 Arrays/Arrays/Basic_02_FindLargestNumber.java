import java.util.*;
public class Basic_02_FindLargestNumber{

    public static int getLargest(int array[]){
        int largest = Integer.MIN_VALUE;
        int small = Integer.MAX_VALUE;
        
        for(int i = 0; i<array.length; i++){
            if(largest<array[i]){
                largest = array[i];
            }
            if(small>array[i]){
                small = array[i];
            }
        }
        System.out.println(small);
        return largest;
    }

    public static void main (String args []){
        int array [] = {1,2,6,3,8};
        System.out.println("Your largest " + getLargest(array));
    }
}