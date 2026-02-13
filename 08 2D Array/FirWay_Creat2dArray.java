import java.util.Scanner;
public class FirWay_Creat2dArray{
    public static void main (String args []){
        Scanner sc = new Scanner(System.in);
        int numbers [][] = new int [3][3];
        for(int i = 0; i<numbers.length; i++){
            for(int j = 0; j<numbers.length; j++){
                numbers[i][j] = sc.nextInt();
            }
        }

    System.out.println("===============================================");

        for(int i = 0; i<numbers.length; i++){
            for(int j = 0; j<numbers.length; j++){
                System.out.print(numbers[i][j] + " ");
            }
            System.out.println();
        }
    }
}