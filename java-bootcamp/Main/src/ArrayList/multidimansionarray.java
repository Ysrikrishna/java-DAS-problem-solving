package ArrayList;

import java.util.Scanner;

public class multidimansionarray {
    public static void main(String[] args) {
//        int[][] arr =new int[3][];
        Scanner in=new Scanner(System.in);
//        int[][] arr= {
//                {1,2,3},//0th index
//                {4,5,6},//1th index
//                {7,8,9}//2nd index
//        };
//        System.out.println(arr[1][0]);
//        input
        int[][] arr2 =new int[3][3];
        for (int i=0;i<arr2.length;i++){
           for (int j=0;j<arr2[i].length ;j++){
               arr2[i][j]=in.nextInt();
           }
        }
//       output
        for (int i=0;i<arr2.length;i++){
            for (int j=0;j<arr2[i].length ;j++){
                System.out.print(arr2[i][j] +" ");
            }
            System.out.println();
        }

    }
}
