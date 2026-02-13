public class Basic_03_BiabanrySearch{

    public static int binSearch(int arr[],int n){
        int start = 0;
        int end = arr.length-1;
        int mid = arr.length/2;
        int c = 0;
        for(int i = 0; i<arr.length/2; i++){
            c++;
            if(arr[mid]==n){
                return mid;
            }
            else if(arr[mid]<n){
                start = mid;
                mid++;
            }
            else{
                end = mid;
                mid--;
            }
        }
        return -1;
    }

    public static void main (String args []){ 
        int number [] = {2,4,6,8,10,12,14};
        int key = 16;
        
        System.out.println(binSearch(number,key));

    }
}