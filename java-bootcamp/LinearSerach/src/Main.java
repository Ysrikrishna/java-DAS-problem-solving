import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int[]nums=new int[10];
        for (int i=0;i<nums.length;i++){
            nums[i]=in.nextInt();
        }
        int target=in.nextInt();
        System.out.println(linearSearch(nums,target));
    }

    // search in the array:return the index if item found
    // otherwise if item is no foud return -1
    static int linearSearch(int[] arr ,int target){
        if(arr.length ==0){
            return -1;
        }
        for(int index=0 ;index<arr.length ;index++){
            if (arr[index] ==target){
                return index;

            }
        }
        return -1;
    }
}