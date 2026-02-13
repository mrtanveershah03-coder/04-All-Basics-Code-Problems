public class Basic02_BionomialCoficent{

    public static int bionomialCoficent (int n, int r){
        int fact_n = factorialOfNumber(n);
        int fact_r = factorialOfNumber(r);
        int fact_nMr = factorialOfNumber(n-r);

        int bionomial = fact_n/(fact_r*fact_nMr);
        return bionomial;
    }

    public static int factorialOfNumber(int x){
        int factTorial = 1;
        for(int i = 1; i<=x; i++){
            factTorial = factTorial * i;
        }
        return factTorial;
    }

    public static void main(String args []){
        System.out.println(bionomialCoficent(5,2));


    }
}