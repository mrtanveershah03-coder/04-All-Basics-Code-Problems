public class ArrayPS {
    public static boolean ChekArray (int num []){
        boolean elementPresent = false;
        int cont = 0;
        for (int i = 0; i<num.length; i++){
            // num[i] = key;
            for(int j = i+1; j<num.length; j++){
                if(num[i]==num[j]){
                    cont++;
                    elementPresent = true;
                }
            }
        }
        System.out.println(cont);
        return elementPresent;
    }
    public static void main (String args []){
        int num [] = {1,1,1,3,3,4,3,2,4,2};
        System.out.println(ChekArray(num));
    }
}