import java.util.*;
public class PrimeInRang{
    public static int chekPrime(int n){
        int c = 0;
        for(int i = 1; i<=n; i++){
            if(n%i==0){
                c++;
            }
        }
        if(c==2){
            return n;
        }
        return -1;
    }
    public static void main (String args []){
        // Scanner sc = new Scanner(System.in);
        // int start = sc.nextInt();
        // int end = sc.nextInt();
        // for(int i = start; i<=end; i++){
        //     if(chekPrime(i)!=-1){
        //         System.out.print(chekPrime(i) + " ");
        //     }
        // }
        // float a = 8.2f;
        // float b = a%3;
        // System.out.print(b);

        int z = 5;
        if(++z > 6 & ++z < 8) {
            System.out.println("Inside If");
            z++;
        }
        System.out.println(z); // Output: 7

    }
}