public class sliding_window {
    public static void main(String[] args) {
         int [] arr ={3,5,7,9,10,90,100,130,140,160,170,180,200,210,230,240,250,260,270,280,290,300,301};
         int target = 100;
        System.out.println(ans(arr,target));
    }
    static int ans(int[] arr,int target){
        // start with the box 2
        int start=0;
        int end =1;

        //condition for the target to lie in the range
        while(target>arr[end]){
            int newStart =end+1;// new =start is like temp
            // double the box value
            //end = previous end + sizeofbox*2
            end =end + (end -start +1)*2;
            start =newStart;
        }
        return binarysearch(arr,target ,start,end);
    }
    static int binarysearch(int[] arr,int target,int start,int end){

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
