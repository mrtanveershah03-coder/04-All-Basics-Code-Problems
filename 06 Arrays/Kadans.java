import java.util.*;
public class Kadans {
    public static void KadanAlgo (int number []){
        int cs = 0;
        int ms = 0;
        for(int i = 0; i<number.length; i++){
            cs = cs + number[i];
            if(cs<0){
                cs = 0;
            }
            ms = Math.max(cs,ms);
        }
        System.out.println("Current sum is : " + cs);
        System.out.println("maximum sum is : " + ms);
        
    }

    public static void main (String args []){
        // int number [] = {-2,-3,4,-1,-2,1,5,-3};
        int number [] = {-1,-2,-3,-4};
        KadanAlgo(number);
    }
}