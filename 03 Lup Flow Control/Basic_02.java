public class Basic_02 {
    public static void main (String args []){
        // int i = 1;
        // for(; i <= 10;){
        //     System.out.println("Hello world");
        //     i++;
        // }

        // int n = 125896;
        // int revers = 0;
        // while (n > 0){
        //     int lastDigit = n%10;
        //     revers = (revers*10) + lastDigit;
        //     n = n/10; 
        // }
        // System.out.print(revers);

        // Break keyword use

        // for(int i = 0; i<=5; i++){
        //     if(i==2){
        //         break;
        //     }
        //     System.out.println(i);
        // }

        for(int i =1; i<=5; i++){
            if(i==3){
                continue;
            }
            System.out.println("number is :" + i);
        }
    }
}