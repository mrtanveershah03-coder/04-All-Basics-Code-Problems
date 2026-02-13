import java.util.*;

public class Lin_01 {
    public static int linearSearch(int number[], int key) {
        for (int i = 0; i <= number.length; i++) {
            if (number[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static int giveMax_Min(int number[]) {
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < number.length; i++) {
            if (max < number[i]) {
                max = number[i];
            }
            if (min > number[i]) {
                min = number[i];
            }
        }
        System.out.println(min);
        return max;
    }

    public static int binarySearch(int value[], int key) {
        int start = 0;
        int end = value.length - 1;
        int conter = 1;
        while (start <= end) {
            conter = conter + 1;
            int mid = (start + end) / 2;

            if (value[mid] == key) {
                return mid;
            } else if (value[mid] < key) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        System.out.println(conter);
        return -1;
    }

    public static void main(String args[]) {
        // int number [] = {4,7,8,2,5,8,40};
        int value[] = { 10, 20, 30, 40, 50, 60, 70 };
        int key = 40;
        // int key = 5;
        // System.out.println(linearSearch(number,key));
        // System.out.println(giveMax_Min(number));

        System.out.println(binarySearch(value, key));
    }
}