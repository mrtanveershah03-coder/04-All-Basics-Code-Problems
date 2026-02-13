public class SubString_05 {
    public static void printSubString(String str){
        int sI = 0;
        int eI = 4;
        String sub = "";
        for(int i = sI; i<eI; i++){
            sub = sub  + str.charAt(i);
        }
        System.out.println(sub);
    }

    public static void Largeststring(String fruit []){
        String largest = fruit[0];
        for(int i = 1; i<fruit.length; i++){
            if(largest.compareTo(fruit[i])<0){
                largest = fruit[i];
            }
        }
        System.out.println(largest);
    }

    public static void StringCompresion (String name){
        StringBuilder name1 = new StringBuilder("");
        for(int i = 0; i<name.length()-1; i++){
            pint cont = 1;
            while()
            }
        }
        System.out.println(name1);
    }

    public static void main (String args []){
        String str = "apple";
        String str1 = "banana";
        // printSubString(str);
        // System.out.println(str.substring(0,4));
        // System.out.println(str1.compareTo(str));

        String fruit [] = {"apple","mango","banana","zebrz"};
        // Largeststring(fruit);

        String name = "aaabbcccdd";
        StringCompresion(name);
    }
}