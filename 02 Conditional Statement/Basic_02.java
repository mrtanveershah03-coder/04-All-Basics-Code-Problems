import java.util.Scanner;
public class Basic_02 {
    public static void main (String args []){
        // largest of three number

        Scanner sc = new Scanner(System.in);
        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // int c = sc.nextInt();
        
        // if (a > b && a > c){
        //     System.out.println("A is largest");
        // }
        // else if (b > a && b > c){
        //     System.out.println("B is Largest");
        // }
        // else{
        //     System.out.println("C is largest");
        // }

        // tarnary operater

        int number = 3;
        String result = number%2==0 ? "Even":"odd";
        // System.out.println(result);

        // check stude pass or fail
        
        // int marks = 30;
        // String results = (marks>=33) ? "pass":"Fail";
        // System.out.println(results);

        // Switch case 

        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        char operater = sc.next().charAt(0);

        Switch (operater){
            case '+' : System.out.println(num1 + num2);
                        break;
            case '-' : System.out.println(num1 - num2);
                        break;
            case '*' : System.out.println(num1 * num2);
                        break;
            case '/' : System.out.println(num1 / num2);
                        break;
            default : System.out.println("wrong Operator");
        }

    }
}