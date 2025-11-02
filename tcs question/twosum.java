import java.util.Arrays;
import java.util.HashMap;

public class twosum {
    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int target = 9;
//
//        // Ensure the array is sorted (if not already sorted)
//        Arrays.sort(arr);
//
//        int left = 0;
//        int right = arr.length - 1;
//
//        while (left < right) {
//            int sum = arr[left] + arr[right];
//
//            if (sum == target) {
//                System.out.println("Pair found: " + arr[left] + ", " + arr[right]);
//                return;
//            } else if (sum < target) {
//                left++;  // Need a bigger sum
//            } else {
//                right--;  // Need a smaller sum
//            }
//        }

//        System.out.println("No pair found");
        System.out.println(Arrays.toString(twoSum(arr,target)));
    }
    public static int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> valueToIndexMap = new HashMap<>();

        for (int index = 0; index < nums.length; index++) {
            int currentValue = nums[index];
            int complement = target - currentValue;
            if (valueToIndexMap.containsKey(complement)) {
                int complementIndex = valueToIndexMap.get(complement);
                return new int[] {complementIndex, index};
            }
            valueToIndexMap.put(currentValue, index);
        }
        return new int[] {};
    }
}
