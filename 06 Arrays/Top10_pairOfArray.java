public class Top10_pairOfArray  {
    public static void pairOfArray (int number []){
        int n = number.length;
        int tp = 0;

        for(int i = 0; i<n; i++){
            for(int j = i+1; j<number.length; j++){
                System.out.print("[ " + number[i] + " " + number[j] + " ]");
                tp++;
            }
            
            System.out.println();
        }
        System.out.println(tp);
    }

    public static void main (String args []){
        int number [] = {2,4,6,8,10};
        pairOfArray(number);
    }
}