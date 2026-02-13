import java.util.*;
public class ChekPanidrom_02 {
    public static void main (String args []){
        String a = "reat";

        for(int i = 0; i<a.length()/2; i++){
            int n = a.length();
            if(a.charAt(i) != a.charAt(n-i-1)){
                System.out.println("false");
            }
            else{
                System.out.println("true");
            }
        }
    
    }
}