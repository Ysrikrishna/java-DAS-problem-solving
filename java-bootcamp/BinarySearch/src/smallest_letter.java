public class smallest_letter {
    public static void main(String[] args) {
        char[] arr={'c','f','j'};
        char target ='d';
        System.out.println(binarysearch(arr,target));
    }
    static char binarysearch(char[] arr,char target){
        int start =0;
        int end = arr.length-1;

        while(start<=end){
            //find the middle elements
//            int mid=(start+end)/2; this int has the low range
            int mid=start+(end-start) /2;
            if(target<arr[mid]){
                end =mid-1;
            } else {
                start =mid+1;

            }
        }
        return arr[start % arr.length];
    }
}
