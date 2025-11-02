public class Findmin {
    public static void main(String[] args) {
        int[] arr={50,322,44,67,-7,2,14,3};
        System.out.println(min(arr));
    }

     static int min(int[] arr) {
         int min= arr[0];
         for(int i : arr){
             if(i<min){
                 min=i;
             }
         }
         return min;
    }
}
