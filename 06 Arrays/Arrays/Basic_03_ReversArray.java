public class Basic_03_ReversArray {
    public static void reversArray(int array []){
        int first = 0;
        int last = array.length-1;
        for(int i = 0; i<array.length/2; i++){
            int temp = array[first];
            array[first] = array[last];
            array[last] = temp;
            first++;
            last--;

        }
    }
    public static void main (String args []){
        int number [] = {1,2,3,4,5,6,7,8};
        reversArray(number);
        for(int i = 0; i<number.length; i++){
            System.out.print(number[i] + " ");
        }
    }
}