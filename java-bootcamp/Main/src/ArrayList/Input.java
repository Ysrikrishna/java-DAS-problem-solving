package ArrayList;

import java.util.Arrays;
import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
////        array of the primatives
//        int[] arr =new int[5];
//        arr[0]=23;
//        arr[1]=45;
//        arr[2]=55;
//        arr[3]=4;
//        arr[4]=5;
////        [23,45,55,4,5]
//        System.out.println(arr[3]);
////        input using for loops
//        for(int i=0;i<arr.length;i++){
//            arr[i]=in.nextInt();
//            System.out.println(arr[i] +" ");
//        }
//        for (int num : arr){
//            System.out.print(num +" ");
//        }
//
//        System.out.print(Arrays.toString(arr));
//        array of the objects
        String[] str =new String[4];
        for (int i=0;i<str.length;i++){
            str[i] =in.next();
        }
        System.out.print(Arrays.toString(str));

    }
}
