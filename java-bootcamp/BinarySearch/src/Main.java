public class Main {
    public static void main(String[] args) {
         int[] arr={-2,-1,2,3,4,52,445,1322};
         int target =-1;
         int ans =binarysearch(arr ,target);
        System.out.println(ans);
    }
    //return the index
    static int binarysearch(int[] arr,int target){
        int start =0;
        int end = arr.length-1;

        while(start<=end){
           //find the middle elements
//            int mid=(start+end)/2; this int has the low range
           int mid=start+(end-start) /2;
           if(target<arr[mid]){
               end =mid-1;
           } else if (target>arr[mid]) {
               start =mid+1;

           }else {
               return mid;
           }
        }
        return -1;
    }
}