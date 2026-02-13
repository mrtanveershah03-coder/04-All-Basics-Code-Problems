import java.util.*;
public class InsertionSort {
    public static void insertion (int number []){
        
        int Largest = Integer.MIN_VALUE;

        for(int i = 0; i<number.length; i++){
            Largest = Math.max(Largest,number[i]);
        }

        int temp [] = new int [Largest+1];

        for(int i = 0; i<Largest; i++){
            temp[i] = 0;

        }

        for(int i = 0; i<Largest; i++){
            temp[number[i]] = temp[number[i]]+1;
        }
    }

    public static void main (String args []){
        int number [] = {3,1,9,7,1,2,4};
        insertion(number);
    }
}