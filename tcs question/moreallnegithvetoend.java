import java.util.Arrays;

public class moreallnegithvetoend {
    public static void main(String[] args) {
        int [] arr ={1,-1,3,2,-7,-5,11,6};
        endnegel(arr , arr.length);
    }

    public static void endnegel(int arr[], int n) {

       int arr1[] = new int[n];
        int index=0;
        for(int i=0 ; i<n;i++){
         if(arr[i]>0){
             arr1[index]= arr[i];
             index++;
         }
        }
        for(int i=0 ; i<n;i++){
            if(arr[i]<0){
                arr1[index]= arr[i];
                index++;
            }
        }
        System.out.println(Arrays.toString(arr1));
    }
}
