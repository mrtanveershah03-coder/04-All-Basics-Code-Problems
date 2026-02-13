import java.util.*;
public class TraipingRainWater{
    public static int trapedWater(int hight[]){

        // variable intilize

        int n = hight.length;
        int maxLeftBondry [] = new int[n];
        int maxRightBondry [] = new int[n];
        int maxLeft = hight[0];
        int maxRight = hight[n-1];
        int trapWater = 0;

        // find left max bondry
        for(int i = 0; i<n; i++){
            if(maxLeft<hight[i]){
                maxLeft = hight[i];
            }
            maxLeftBondry[i] = Math.max(hight[i],maxLeft);
            System.out.print(maxLeftBondry[i] + " ");
            // 4 4 4 6 6 6 6
        }
        System.out.println();
        // find Right max bondry

        for(int i = n-1; i>=0; i--){
            if(maxRight<hight[i]){
                maxRight = hight[i];
            }
            maxRightBondry[i] = Math.max(hight[i],maxRight);
            System.out.print(maxRightBondry[i] + " ");
            // 6 6 6 6 5 5 5
        }
        System.out.println();

        // calculte traped water
        for(int i = 0; i<n; i++){
           trapWater = trapWater + ((Math.min(maxRightBondry[i],maxLeftBondry[i]))-hight[i]);
           System.out.print(trapWater+ " ");
        }
        System.out.println();
        return trapWater;
    }

    public static void main (String args []){
        int hight [] = {0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.println(trapedWater(hight));
    }
}