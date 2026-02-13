public class StringCompresion_04 {
    public static void StringComprerss (String str){
        String st = ""; 
        int cont = 1;
        for(int i = 0; i<str.length()-1; i++){
            
            if(str.charAt(i)==str.charAt(i+1)){
                cont++;
            }
            else{
                st = st + "" +str.charAt(i) + cont;
                cont=1;

            }
            
        }
        // st = st + "" +str.charAt(i) + cont;

        System.out.println(st);

    }

    public static void main (String args []){
        String str = "abcd"; //"aaabbcccdd";
        // StringComprerss(str);

        String n1 = "tanveer";
        String n2 = "tanveer";
        String n3 = new String("tanveer");
        System.out.println(n1==n2); // they showing true
        System.out.println(n1==n3); // they showing false
        System.out.println(n1.equals(n3)); // they showing true
    }
}