import java.util.Arrays;

public class rotatearr {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        goodrotate(arr ,3);
    }

    public static void easyrotate(int[] arr) {
        int n = arr.length;
        int temp = arr[n - 1];
        for (int i = n - 1; i > 0; i--) {
            arr[i] = arr[i - 1];
        }
        arr[0] = temp;
        System.out.println(Arrays.toString(arr));
    }

    public static void goodrotate(int[] arr,int k) {
        for (int i = 0; i < k; i++) {
            int s = 0;
            int e = arr.length - 1;

            int temp = arr[e];
            arr[e] = arr[s];
            arr[s] = temp;
            s++;
//        System.out.println(Arrays.toString(arr));

            while (s != e) {
                int temp1 = arr[e];
                arr[e] = arr[s];
                arr[s] = temp1;
                s++;
            }

            System.out.println(Arrays.toString(arr));

        }
    }
}
