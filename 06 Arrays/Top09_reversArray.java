public class Top09_reversArray {
    public static void RvSArray (int number []){
        int start = 0;
        int end = number.length-1;
        
        while (start<end){
            int temp = 0;
            temp = number[end];
            number[end] = number[start];
            number[start] = temp;

            start++;
            end--;
        }
    }

    public static void main (String args []){
        int number [] = {1,2,3,4,5,6};
        RvSArray(number);

        for(int i = 0; i<number.length; i++){
            System.out.println(number[i]);
        }
    }
}