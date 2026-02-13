public class SpiralMatrix {
    public static void printSpiralMatrix(int matRix[][]){
        int n = matRix.length;
        int startRow = 0;
        int endRow = n-1;
        int startColum = 0;
        int endColum = n-1;

        for(int i = 0; i<n/2; i++){
            for(int j = 0; j<n/2; j++){
                System.out.println()
            }
        }

    }
    public static void main (String args []){
        int matRix [][] = {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        printSpiralMatrix(matRix);
    }
}