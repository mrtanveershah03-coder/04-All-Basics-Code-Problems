public class ArrayAssingment {
    public static int findTarget (int num [] ,int target){
        int first = 0;
        int last = num.length-1;
        while(first<=last){
            int mid = (first+last)/2;
            if(num[mid]==target){
                return mid;
            }
            else if(target<num[mid] && target>=num[first]){
                // chek in left side of array
                last = mid-1;
            }else{
                // chek right side of array
                first = mid+1;
            }
        }
        return -1;
    }

    public static void printTripleValue (int nums []){
        for(int i = 0; i<nums.length; i++){
            for(int j = i+1; j<nums.length-1; j++){
                int k = j+1;
                if((nums[i] + nums[j] + nums[k])==0){
                    System.out.println( "[" + nums[i] + " " + nums[j] + " " + nums[k] + "]");
                }
            }
        }
    }

    public static void main (String args []){
        // int num [] = {4,5,6,7,0,1,2};
        // int target = 2;
        // System.out.println(findTarget(num,target));

// ================================================

        int nums [] = {-1,0,1,2,-1,4};
        printTripleValue(nums);
    
    }
}