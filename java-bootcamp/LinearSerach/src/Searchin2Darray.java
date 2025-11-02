import java.util.Arrays;

public class Searchin2Darray {
    public static void main(String[] args) {
        int[][] arr={
                {24,4,5},
                {13,32,6},
                {66,44,7},
                {11,15}
        };
        int target =44;
        int[] ans =search(arr ,target);
        System.out.println(Arrays.toString(ans));
        System.out.println(max(arr));
    }

     static int[] search(int[][] arr, int target) {
          for(int row=0; row<arr.length; row++){
              for (int col=0;col<arr[row].length;col++){
                  if(arr[row][col]==target){
                      return new int[]{row,col};
                  }
              }
          }
          return new int[]{-1,-1};
    }
    static int max(int[][] arr ) {
        int max=Integer.MIN_VALUE;
        for(int row=0; row<arr.length; row++){
            for (int col=0;col<arr[row].length;col++){
                if(arr[row][col]>max){
                    max=arr[row][col];
                }
            }
        }
        return max;
    }
}
