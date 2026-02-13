import java.util.*;
public class CountingSort {
    public static void contSort (int value []){
        int largest = Integer.MIN_VALUE;

        for (int i = 0; i<value.length; i++){
            largest = Math.max(largest,value[i]);
        }

        // System.out.println(largest);

        int helperArray [] = new int [largest+1];
        for(int i = 0; i<=largest; i++){
            helperArray[value[i]]++;
        }

        int j = 0;
        int con = 0;
        for(int i = 0; i<value.length; i++){
            while (helperArray[i]>0){
                value[j] = i;
                j++;
                con++;
                helperArray[i]--;
            }
        }

        for(int i = 0; i<value.length; i++){
            System.out.print(value[i] + " ");
        }

        System.out.println();


        System.out.println(con);

    }

    public static void main (String args []){
        int value [] = {1,4,1,3,2,4,3,7};
        contSort(value);
    }
}