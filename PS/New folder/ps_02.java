public class ps_02 {
    public static boolean chekArray (int num []){
        boolean result = false;
        for(int i = 0; i<num.length; i++){
            for(int j = i+1; j<num.length; j++){
                if(num[i]==num[j]){
                    result = true;
                }
            }
        }
        return result;
    }

    public static boolean Monotonic (int arr []){
        boolean my = true;
        for(int i = 0; i<arr.length-1; i++){
            if(arr[i]>arr[i+1]){
                my = false;
            }
        }
        return my;
    }

    public static void lonlyNumber(int number []){
        for(int i = 0; i<number.length; i++){
            int temp1 = number[i] + 1;
            int temp2 = number[i] - 1;
            
            if(temp1!=number[i] && temp2!=number[i]){
                System.out.println(number[i]);
            }
            
        }

    }

    public static void main (String args[]){
        // int num [] = {1,1,1,3,3,4,3,2,4,2};
        // System.out.println(chekArray(num));
        // int arr [] = {1,5,4,6};
        // System.out.println(Monotonic(arr));
        int number [] = {1,2,5,3};
        lonlyNumber(number);
    }
}