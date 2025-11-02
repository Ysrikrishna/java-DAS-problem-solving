import java.util.Arrays;

public class selectionsort {
    public static void main(String[] args) {
         int[] arr ={2,1,- 5,3,4};
         insertionsort(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void insertionsort(int[] arr){
        for(int i=0;i<arr.length-1 ;i++){
            for(int j=i+1;j>0;j--){
                if(arr[j] <arr[j-1]){
                    int temp =arr[j];
                    arr[j]=arr[j-1];
                    arr[j-1]=temp;

                }else{
                    break;
                }
            }
        }
    }



    static void selection(int [] arr){
        for(int i=0;i<arr.length;i++){
            //find the max item in the remaining array and swap with carrect index
            int last =arr.length-i-1;
            int max =max(arr,0,last);
            if(arr[max]>arr[last]){
                int temp =arr[last];
                arr[last]=arr[max];
                arr[max]=temp;
            }
        }

    }
    static int max(int[] arr, int start ,int end){
        int max= start;
        for(int i=start; i<end;i++){
            if(arr[max]<arr[i]){
                max=i;
            }
        }
        return max;

    }
}
