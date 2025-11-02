public class rotated_binarySearch {
    public static void main(String[] args) {
    int[] arr ={4,4,4,6,1,2,3};
    int target =3;
        System.out.println(search(arr,target));
    }
    static int search(int[] nums, int target) {
           int pivot = findpivotwithdu(nums);

           // if you did not find a pivot , it means the array is not rotated
        if(pivot == -1){
            // just do normal binary search
            return binarysearch(nums , target ,0,nums.length-1);
        }
        // if pivot is found you have found 2 ase sorted arrays
        if(nums[pivot] == target){
            return pivot;
        }else if(target >= nums[0]){
            return binarysearch(nums ,target,0,pivot-1);
        }else{
            return binarysearch(nums,target,pivot+1,nums.length-1);
        }
    }
    static  int findpivot(int []arr){
        int start =0;
        int end =arr.length-1;
        while (start<=end){
            int mid=start +(end-start)/2;
            //4 case over here
            if(mid <end && arr[mid]>arr[mid+1]){
                return mid;
            }else if (mid>start && arr[mid]<arr[mid-1]){
                return mid-1;
            }
            if(arr[mid]<=arr[start]){
                end=mid -1;
            }else{
                start=mid+1;
            }
        }
        return  -1;
    }
    static  int findpivotwithdu(int []arr){
        int start =0;
        int end =arr.length-1;
        while (start<=end){
            int mid=start +(end-start)/2;
            //4 case over here
            if(mid <end && arr[mid]>arr[mid+1]){
                return mid;
            }else if (mid>start && arr[mid]<arr[mid-1]){
                return mid-1;
            }
           //if elements for start ,end,mid is equal then just skip the duplics
            if(arr[mid] == arr[start]  && arr[mid]==arr[mid]){
                //skip
                if(arr[start] >arr[start+1]){
                    return start;
                }
                start++;
                if(arr[end]<arr[end-1]){
                    return end-1;
                }
                end--;

            }
            else if (arr[start]<arr[mid] || (arr[start] ==arr[mid] && arr[mid]>arr[end])){;
              start =mid+1;
            }else{
                end =mid-1;
            }
        }
        return  -1;
    }
    static int binarysearch(int[] arr,int target ,int start,int end){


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
