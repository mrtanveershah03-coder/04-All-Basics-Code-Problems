import java.util.*;
public class top13_TrappingWater {

    // public static int trappingRainWater (int hight []){
    //     int n = hight.length-1;
    //     int rightMaxBondry [] = new int [n];
    //     rightMaxBondry[0] = 4;
    //     int leftMaxBondry [] = new int [n];
    //     leftMaxBondry[0] = 5;
    //     int tapWater = 0;

    //     for(int i = 0; i<n; i++){
    //         rightMaxBondry[i] = Math.max(hight[i+1],rightMaxBondry[i]);
    //         leftMaxBondry[n-1] = Math.max(hight[n-1],leftMaxBondry[i]);
    //         int waterLavel = hight[i]-(Math.min(rightMaxBondry[i],leftMaxBondry[i]));
    //         tapWater = tapWater + (waterLavel-hight[i]);  

    //     }

    //     for(int i = 0; i<hight.length; i++){
    //         System.out.print(leftMaxBondry[i] + " ");
    //     }

    //     return tapWater;

    // }

    public static int TRW (int hight []){
        // Calculate th left side of maximum bondry
        int leftMax [] = new int [hight.length];
        leftMax[0] = hight[0];

        // Calculate th right  side of maximum bondry
        int rightMax [] = new int [hight.length];
        rightMax[hight.length-1] = hight[hight.length-1];

        int trappingWater = 0;

        // loop 
        for(int i = 1; i<hight.length; i++){
            leftMax[i] = Math.max(leftMax[i-1],hight[i]);       
            rightMax[hight.length-1-i] = Math.max(rightMax[hight.length-i],hight[hight.length-i-1]);

        }

        for(int i = 0; i<hight.length; i++){
            int waterLavel = Math.min(rightMax[i],leftMax[i]);
            trappingWater = trappingWater + (waterLavel-hight[i]);
        }

        for(int i = 0; i<leftMax.length; i++){
            System.out.println(leftMax[i]);
        }
        
        return trappingWater;
    }

    public static void main (String args []){
        int hight [] = {0,1,0,2,1,0,1,3,2,1,2,1};
        // System.out.println(trappingRainWater(hight));
        // System.out.println(hight[0-1]);
        System.out.print(TRW(hight));

    }
}