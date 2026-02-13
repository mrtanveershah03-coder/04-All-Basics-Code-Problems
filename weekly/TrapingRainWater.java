import java.util.*;
public class TrapingRainWater {

    public static void trappingWater (int hight []){
        int  n = hight.length;
        // calculate the left max bondry
        int lefttmax [] = new int [n];
        lefttmax[0] = hight[0];

        int rightmax [] = new int [n];
        rightmax[n-1] = hight[n-1]; 

        int trappedWater = 0;
        
        for(int i = 1; i<n; i++){
            lefttmax[i] = Math.max(hight[i],lefttmax[i-1]);
            rightmax[n-i-1] = Math.max(hight[n-i],rightmax[n-i]);
        }

        for(int i = 0; i<n; i++){
        //    int waterLavel = Math.min(rightmax[i],lefttmax[i]);
        //    trappedWater = trappedWater + (waterLavel-hight[i]);
            System.out.print(rightmax[i] + " ");
        }
        // return trappedWater;
    }

    public static void main (String args []){
        int hight [] = {4,2,0,6,3,2,5};
        // System.out.println(trappingWater(hight));
        trappingWater(hight);
    }
}