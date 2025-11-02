import java.util.ArrayList;
import java.util.Arrays;

public class PascalTriangle {
    public static void main(String[] args) {
        int n=5;
        int [][] arr = new int[n][];

        for(int i=0;i<n;i++){
            arr[i] =new int[i+1];
            arr[i][0]=1;
            arr[i][i]=1;
            for(int j=1;j<i;j++){
                arr[i][j]=arr[i-1][j-1]+arr[i-1][j];
            }
            System.out.println(Arrays.toString(arr[i]));
        }
    }
}
