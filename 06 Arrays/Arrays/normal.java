public class normal {
    public static void update(int number[],int x){
        for(int i = number.length-1; i>=0; i--){
            System.out.println(number[i]);
        }
    }
    public static void main (String args []){
        int number [] = {1,2,3,4,5};
        int n = 10;
        update(number,n);

        for(int i =0; i<number.length; i++){
            System.out.println(number[i]);
        }
    }
}