package Recursion1.src;

import java.lang.reflect.Array;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;

public class patterns {
    public static void main(String[] args) {
//
//        fun(4, 0);
//        triangle(0, 0, 4);
        int[] arr = {4,5, 3, 2, 1};
//        BubbleSort(arr.length-1,0,arr);
//        System.out.println(Arrays.toString(arr));
        selectionSort(arr.length, 0, arr, 0);
        System.out.println(Arrays.toString(arr));

    }

    private static void triangle(int r, int c, int n) {
        if (r == n) {
            return;
        }
        if (r >= c) {

            triangle(r, c + 1, n);
            System.out.print("*");
        } else {

            triangle(r + 1, 0, n);
            System.out.println();
        }
    }

    static void fun(int r, int c) {
        if (r == 0) {
            return;
        }
        if (c < r) {

            fun(r, c + 1);
            System.out.print("*");

        } else {

            fun(r - 1, 0);
            System.out.println();
        }

    }

    static void BubbleSort(int r, int c, int[] arr) {
        if (r == 0) {
            System.out.println();
            return;
        }
        if (c < r) {
            if (arr[c] > arr[c + 1]) {
                int temp = arr[c];
                arr[c] = arr[c + 1];
                arr[c + 1] = temp;
            }
            BubbleSort(r, c + 1, arr);

        } else {
            BubbleSort(r - 1, 0, arr);
        }

    }

    static void selectionSort(int r, int c, int[] arr, int max) {
        if (r == 0) {
            return;
        }
        if (c < r) {
            if (arr[c] > arr[max]) {
                selectionSort(r, c + 1, arr, c);
            } else {
                selectionSort(r, c + 1, arr, max);
            }
        } else {
            int temp = arr[max];
            arr[max] = arr[r - 1];
            arr[r-1] = temp;
            selectionSort(r - 1, 0, arr, 0);
        }

    }

}
