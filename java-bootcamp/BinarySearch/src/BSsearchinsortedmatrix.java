import java.util.Arrays;

public class BSsearchinsortedmatrix {
    public static void main(String[] args) {
         int[][]arr ={
                 {1,2,3},
                 {4,5,6},
                 {7,8,9}
         };
        System.out.println(Arrays.toString(search(arr,9)));

    }
    static int[] binarySearch(int[][]matrix ,int row,int cStart,int cend,int target){
        while (cStart<=cend){
            int mid =cStart+(cend-cStart)/2;
            if(matrix[row][mid] ==target){
                return new  int[]{row,mid};
            }
            if(matrix[row][mid]<target){
                cStart =mid+1;
            }else{
                cend=mid -1;
            }
        }
        return  new int[]{-1,-1};
    }
    static int[] search(int[][] matrix,int target){
        int rows=matrix.length;
        int cols =matrix.length;

        if (rows ==1){
              return binarySearch(matrix ,0,0,cols-1,target);

        }
        int rStart =0;
        int rEnd =rows-1;
        int cmid =cols/2;
        // run the loop till 2 row are remaining
        while (rStart < rEnd -1){
            int mid =rStart +(rEnd-rStart)/2;
            if(matrix[mid][cmid] ==target){
                return new int[]{mid,cmid};
            }
            if(matrix[mid][cmid]<target){
                rStart =mid;
            }else {
                rEnd =mid;
            }
        }
        // now we have two rows
        // chech ewhether the target is in the col of 2 rows
        if(matrix[rStart][cmid] ==target){
            return new int[]{rStart,cmid};
        }
        if(matrix[rStart+1][cmid] ==target){
            return new int[]{rStart+1 ,cmid};
        }
        //search in 1 st half
        if(target<= matrix[rStart][cmid-1]) {
            return binarySearch(matrix,rStart,0,cmid-1,target);
        }
        //search in 2 nd half
        if(target >= matrix[rStart][cmid+1] ){
            return binarySearch(matrix,rStart,cmid+1,cols-1,target);

        }
        //search in 3 rd half
        if(target <= matrix[rStart+1][cmid-1]){
            return binarySearch(matrix,rStart+1,0,cmid-1,target);

        }
        //search in 4 th half
        else{
            return binarySearch(matrix,rStart+1,cmid +1,cols-1,target);

        }
    }
}
