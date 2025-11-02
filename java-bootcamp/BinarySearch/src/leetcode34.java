import java.util.Arrays;

public class leetcode34 {
    public static void main(String[] args) {
        int[] arr ={5,7,7,8,8,10};
        int target =8;
        int[] arr1;
        arr1 =  searchRange(arr, target);
        System.out.println(Arrays.toString(arr1));
    }
    static int[] searchRange(int[] arr, int target) {
        int[] ans ={-1,-1};
        // check for first occurrence if target first
        ans[0] =search(arr ,target,true);
        ans[1] =search(arr,target,false);


        return ans;
    }
//    thisfuntion just returns the index value of target
   static   int search(int[] nums,int target ,boolean findstartindex){
        int ans =-1;
        int start =0;
        int end = nums.length-1;

        while(start<=end){
            //find the middle elements
//            int mid=(start+end)/2; this int has the low range
            int mid=start+(end-start) /2;
            if(target<nums[mid]){
                end =mid-1;
            } else if (target>nums[mid]) {
                start =mid+1;

            }else {
                //potential ans found
                ans =mid;
                if(findstartindex ){
                    end =mid-1;
                }else{
                    start =mid+1;
                }
            }
        }
        return ans;
    }
}
