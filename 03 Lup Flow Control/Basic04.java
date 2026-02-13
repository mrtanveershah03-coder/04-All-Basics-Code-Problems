import java.util.Scanner;
public class Basic04{
    public static void main (String args []){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number ");
        int n = sc.nextInt();
        int conter = 0;
        for(int i = 1; i <= n; i++){

            if(n%i==0){
                conter++;
            }
        }
        if(conter==2){
            System.out.println(n + " Is a prime number");
        }
        else{
            System.out.println(n + " Not prime number");
        }

    }
}