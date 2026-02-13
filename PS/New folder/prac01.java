public class prac01 {

    public static void Bubble (int arr []){
        for(int i = 0; i<arr.length; i++){
            for(int j = 0; j<arr.length-i-1; j++){
                if(arr[j]<arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    public static void selection (int arr []){
        for(int i = 0; i<arr.length; i++){
            int min = i;
            for(int j =i+1; j<arr.length; j++){
                if(arr[min]<arr[j]){
                    min = j;
                }
            }
            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }
    }

    public static void main (String args []){
        int arr [] = {3,6,2,1,8,7,4,5,3,1};
        // Bubble(arr);
        selection(arr);
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}