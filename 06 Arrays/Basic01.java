import java.util.Scanner;
public class Basic01 {
    public static void main (String args []){
        Scanner sc = new Scanner(System.in);
        int marks [] = new int [50];
        // String names [] = {"tanveer","shah"};
        // System.out.println(names.length);
        marks[0] = sc.nextInt(); //phy
        marks[1] = sc.nextInt(); //che
        marks[2] = sc.nextInt(); //math

        System.out.println("marks of phy : " + marks[0]);
        System.out.println("marks of che : " + marks[1]);

        marks[2] = 100;
        System.out.println("marks of math : " + marks[2]);

    }
}