public class DeimalToBinary {
    public static int decToBin(int x){
        int m = x;
        int rimender = 0;
        int tempNumber = 0;

        while(m!=0){
            rimender = m%2;
            tempNumber = tempNumber*10+rimender;
        }

        return tempNumber;
    }
    public static void main (String args []){
        System.out.println(decToBin(13));
    }

}