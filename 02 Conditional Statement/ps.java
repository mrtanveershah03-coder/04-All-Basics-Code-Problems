import java.util.Scanner;
public class ps {
    public static void main (String [] args ){
        // double temp = 103.05;
        // if(temp > 100){
        //     System.out.println("You Have A Fever");
        // }
        // else{
        //     System.out.println("You dont Have A Fever");
        // }

        // Question 3 : Write a Java program to input week number(1-7) and print day of week name
            // using switch case

        Scanner sc = new Scanner(System.in);
        int day = sc.nextInt();
        switch (day){
            case 1 : System.out.println("manday");
                        break;
            case 2 : System.out.println("duesday");
                        break;
            case 3 : System.out.println("wednessday");
                        break;
            case 4 : System.out.println("thusday");
                        break;
            case 5 : System.out.println("friday");
                        break;
            case 6 : System.out.println("saterday");
                        break;
            default : System.out.println("Sunday");
        }
        
    }
}