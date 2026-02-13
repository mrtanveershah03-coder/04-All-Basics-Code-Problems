import java.util.Scanner;
public class Basic_01 {
    public static void main (String args []){
        // int A = 1;
        // int B = 3;
        // if (A>B){
        //     System.out.println("A is Grether");
        // }
        // else{
        //     System.out.println("B is Grether");
        // }

        // number is or odd

        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();

        if (number%2==0){
            System.out.println("Number is even ");
        }
        else{
            System.out.println("Number is odd ");
        }


    }
}