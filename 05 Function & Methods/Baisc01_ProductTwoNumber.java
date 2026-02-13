import java.util.Scanner;
public class Baisc01_ProductTwoNumber {

    public static int productTwoNumber(int x, int y){
        int product = x*y;
        // System.out.println(product);
        return product;
    }

    public static void main (String args []){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Num 1 : ");
        int num1 = sc.nextInt();
        System.out.print("Enter Num 2 : ");
        int num2 = sc.nextInt();

        // System.out.println(productTwoNumber(num1,num2));
        int product = productTwoNumber(num1,num2);
        System.out.println("Product Is : " + product);
    }
}