import java.util.*;
public class SellAndBuyStock{
    public static int calCulateProfit(int prices []){
        int buyPrice = prices[0];
        int profit = Integer.MAX_VALUE;
        int maxProfit = 0;
        for(int i = 0; i<prices.length-1; i++){
            if(buyPrice<prices[i+1]){
                profit = prices[i+1] + buyPrice;
                maxProfit = Math.max(maxProfit,profit);
            }
            else{
                buyPrice = prices[i+1];
            }
        }
        return profit;
    }
    public static void main (String args []){
        int prices [] = {7,1,5,3,6,4}; 
        System.out.println(calCulateProfit(prices));
    }
}