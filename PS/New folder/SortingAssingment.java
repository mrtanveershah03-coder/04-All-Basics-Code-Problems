import java.util.*;
public class SortingAssingment {
    public static void BubbleSort (int arr []){
        for(int i = 0; i<arr.length; i++){
            for(int j = i+1; j<arr.length; j++){
                if(arr[i]>arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }

    public static void selectionSort(int arr []){
        for(int i = 0; i<arr.length; i++){
            int Min = Integer.MAX_VALUE;
            for(int j = i; j<arr.length; j++){
                Min = Math.min(Min,arr[j]);
            }
            System.out.println(Min);
        }

    }

    public static void main (String args[]){
        int arr [] = {3,6,2,1,8,7,4,5,3,1};
        // BubbleSort(arr);
        selectionSort(arr);
        // for(int i = 0; i<arr.length; i++){
        //     System.out.print(arr[i] + " ");
        // }
    }
}