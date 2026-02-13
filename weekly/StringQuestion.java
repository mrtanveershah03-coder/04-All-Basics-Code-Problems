import java.util.*;
public class StringQuestion {

     public static boolean CheckFun(String name){

        for(int i = 0; i<name.length()/2; i++){
            int temp = name.length()-1-i;
            if(name.charAt(i) != name.charAt(temp)){
                return false;
            }
        }
        return true;

    }
    public static void main (String args []){
        // String Direction = "WNEENESENNE";
        // int x = 0;
        // int y = 0;
        // for(int i = 0; i<Direction.length(); i++){
        //     char dec = Direction.charAt(i);

        //     if(dec=='N'){
        //         y++;
        //     }
        //     else if(dec=='S'){
        //         y--;
        //     }
        //     else if(dec=='E'){
        //         x++;;
        //     }
        //     else{
        //         x--;
        //     }
        // }
        // int X2 = x*x;
        // int Y2 = y*y;
        // float path = (float)Math.sqrt(Y2+X2);
        // System.out.println(path);

        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        System.out.println(CheckFun(name));


    }
}