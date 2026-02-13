public class Bin02 {
    public static int Bianary (int marks [],int key){
        int first = 0;
        int last = marks.length-1;
        int cont = 0;

        while(first<=last){
            cont = cont +1;
            int mid = (first+last)/2;
            
            if(marks[mid]==key){
                return mid;
            }
            else if (marks[mid]>key){
                first = mid+1;
            }
            else{
                last = mid - 1;
            }
            // System.out.println(cont);
        }
        
        return -1;
    }

    public static void main (String args []){
        int marks [] = {70,60,50,40,30,20,10};
        int key = 40;
        System.out.println(Bianary(marks,key));
    }
}