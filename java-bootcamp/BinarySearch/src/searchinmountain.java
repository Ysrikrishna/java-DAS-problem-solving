public class searchinmountain {
    public static void main(String[] args) {
        int []arr ={1,2,3,4,5,3,1};
        int target= 3;
        System.out.println(search(target,arr));
    }
    static int search(int target,int [] arr) {
         int peak = peakIndexInMountainArray(arr);
         int firstTry =orderAgnosticBS(arr,target,0,peak);
         if (firstTry !=-1){
             return firstTry;
        }
         return orderAgnosticBS(arr,target,peak+1,arr.length-1);
    }
    static int peakIndexInMountainArray(int[] arr) {
        int start=0;
        int end =arr.length-1;

        while(start<end){
            int mid =start+(end-start)/2;
            if(arr[mid]>arr[mid+1]){
                end=mid;
            }else {
                start=mid+1;

            }
        }
        //in the end,start ==end which is peak element
        return start;
    }
    static  int orderAgnosticBS(int []arr,int target ,int start ,int end){
        boolean isASC =arr[start]<arr[end];
        while(start<=end){
            //find the middle elements
//            int mid=(start+end)/2; this int has the low range
            int mid=start+(end-start) /2;
            if(arr[mid] == target){
                return mid;
            }else{
                if(isASC ){
                    if(target<arr[mid]){
                        end =mid-1;
                    } else if (target>arr[mid]) {
                        start =mid+1;

                    }
                }else{
                    if(target>arr[mid]){
                        end =mid-1;
                    } else if (target<arr[mid]) {
                        start =mid+1;

                    }
                }
            }

        }
        return -1;
    }
}
