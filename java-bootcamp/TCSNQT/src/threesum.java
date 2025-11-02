import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class threesum {


    public static void main(String[] args) {
        int []arr={-1,0,1,2,-1,-4};
//        sumneartag();

        sum3zero(arr);
    }

    private static void sumneartag() {
        int[] arr = {-1, 1, 3, 2, 4};
        int target = 5;
        int min = Integer.MAX_VALUE;
        int closestSum = 0;

        Arrays.sort(arr);

        for (int i = 0; i < arr.length - 2; i++) {
            int left = i + 1;
            int right = arr.length - 1;

            while (left < right) {
                int sum = arr[i] + arr[left] + arr[right];

                if (Math.abs(target - sum) < Math.abs(target - min)) {
                    min = sum;
                    closestSum = sum;
                }

                if (sum > target) {
                    right--;
                } else if (sum < target) {
                    left++;
                } else {
                    // sum == target, exact match
                    System.out.println(sum);
                    return;
                }
            }
        }
        System.out.println(closestSum);
    }

    private static void sum3zero(int[] arr) {
        Arrays.sort(arr);
        HashSet<ArrayList<Integer>> set = new HashSet<>();
        for (int i = 0; i < arr.length - 2; i++) {
            int left = i + 1;
            int right = arr.length - 1;
            while (left < right) {
                int sum = arr[i] + arr[left] + arr[right];
                if (sum == 0) {
                    ArrayList<Integer> arr1 = new ArrayList<>();
                    arr1.add(arr[i]);
                    arr1.add(arr[left]);
                    arr1.add(arr[right]);
                    set.add(arr1);
                    left++;
                }else if(sum >0){
                    right --;
                }else if( sum<0){
                    left++;
                }


            }
        }
        System.out.println(set);
        return;
    }


}


