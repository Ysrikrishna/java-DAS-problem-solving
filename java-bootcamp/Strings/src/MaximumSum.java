public class MaximumSum {
    public static void main(String[] args) {
        int []arr ={-2,1,-3,4,-1,2,1,-5,4};
        maxSubArray(arr);
    }

    private static void maxSubArray(int []arr) {
        int currentSum= 0;
        int maxSum=0;
        for(int i=0; i<arr.length;i++){
            currentSum = currentSum+arr[i];
            maxSum =Math.max(currentSum,maxSum);
            if(currentSum<0){
                currentSum=0;
            }
        }
        System.out.println(maxSum);
    }
}
