public class Basic_Bits_01 {
    public static void main (String args []){
        int number = 3;
        if((number & 1) == 0){
            System.out.println("Even");
        }
        else{
            System.out.println("odd");
        }
    }
}