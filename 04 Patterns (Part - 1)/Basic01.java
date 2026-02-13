public class Basic01 {
    public static void main (String args []){
        // int n = 4;
        // // outer loop 4 time run
        // for (int i = 1; i<=n; i++){
        //     // Innear Loop line times
        //     for(int j = 1; j<=i; j++){
        //         System.out.print(" * ");
        //     }
        //     // for new line
        //     System.out.println();

        // }

        // =============================================================

        // Inverted star Pattern
        // int n = 4;
        // // outer loop run 4 times
        // for(int i = 0; i<n; i++){
        //     // inner loop rub n-i 
        //     for(int j =0; j<n-i; j++){
        //         System.out.print(" * ");
        //     }
        //     System.out.println();
        // }



        // =======================Hafe Piramed pattern ======================

        // int n = 4;
        // for(int i = 1; i<=n; i++){
        //     for(int j = 1; j<=i; j++){
        //         System.out.print(j + " ");
        //     }
        //     System.out.println();
        // }


        // ============================Charrector patwrn ==========================

        char ch = 'A';
        int n = 4;
        for(int i = 1; i<=n; i++){

            for(int j = 1; j<=i; j++){
                System.out.print(ch + " ");
                ch++;
            }
            System.out.println();
        }
    }
}