public class Basic_04_SubAarray {

    public static void subArrays(int number[]){
        for(int i = 0; i<number.length; i++){
            for(int j = 0; j<number.length; j++){
                for(int k = 0; k<j+i; k++){
                    System.out.print(number[k] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }
    public static void main (String args []){
        int number [] = {2,4,6,8,10};
        subArrays(number);
    }
    /*
    2
    2 4
    2 4 6
    2 4 6 8
    2 4 6 8 10
    */
}