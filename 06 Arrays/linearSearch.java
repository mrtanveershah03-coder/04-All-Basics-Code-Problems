public class linearSearch {

    public static void linSerch(String manue [], String key){
        for(int i = 0; i<manue.length; i++){
            if(manue[i]==key){
                System.out.println("your key index is : " + i);
            }
        }
    }

    public static void main (String args []){
        String manue [] = {"samosa","puha","momos","apple"}; 
        // int number [] = {2,4,6,8,10,12,14,16};
        // int key = 10;
        // linSerch(number,key);

        String key = "apple";
        linSerch(manue,key);


    }
}