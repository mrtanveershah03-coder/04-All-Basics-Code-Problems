public class Top_12_subArraySum{

    public static void subArraysSum(int number[]){
        int max = Integer.MIN_VALUE;
        for(int i = 0; i<number.length; i++){

            for(int j = 0; j<number.length; j++){
                int sum = 0;
                for(int k = i; k<=j; k++){
                    sum = sum + number[k];
                    if(max<sum){
                        max = sum;
                    }
                }
           }
        }
        System.out.println("Max Sub Arrays Sum = " + max);
    }

    public static void main (String args []){
        int number [] = {1,-2,6,-1,3};
        subArraysSum(number);
    }
}