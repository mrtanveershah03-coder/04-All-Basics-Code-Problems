import java.util.*;
public class Basic01 {

    public static boolean Issorted (int a []){
        boolean b = true; 
        for(int i = 0; i<a.length-1; i++){
            if(a[i]>a[i+1]){
                b = false;
            }
        }
        return b;
    }

    public static void secondLargest (int a []){
        int largest = Integer.MAX_VALUE;
        for(int i = 0; i<a.length; i++){
            largest = Math.max(largest,a[i]);
        }
        for(int i = 0; i<a.length; i++){
            if(a[i]<=a[i+1])
        }
    }

    public static void main (String args []){
        int a [] = {1,2,3,4,5,6};
        System.out.println(Issorted(a));
    }
}