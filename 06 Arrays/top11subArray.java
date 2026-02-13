public class top11subArray {

    public static void printSubArray(int number[]){
        for(int i = 0; i<number.length; i++){
            int max = Integer.MIN_VALUE;
            int min = Integer.MAX_VALUE;
            for(int j = i; j<number.length; j++){

                int sum = 0;
                for(int k = i; k<=j; k++){
                    System.out.print(number[k] + " ");
                    sum = sum + number[k];

                    if(max<sum){
                        max = sum;
                    }
                    if(min>sum){
                        min = sum;
                    }
                }

                System.out.print(" = " + sum);
                System.out.println();

                
                
            }
            System.out.print("\n"+ "Max = " + max);
            System.out.print("   min = " + min);
            System.out.println("\n");
        }
    }

    public static void main (String args []){
        int number [] = {2,4,6,8,10};
        printSubArray(number);
    }
}