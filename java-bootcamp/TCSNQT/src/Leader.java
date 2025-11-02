public class Leader {
    public static void main(String[] args) {
        int [] arr={16,17,4,3,5,2};
        int n=arr.length-1;
        int rightmax=arr[n];
        System.out.println(rightmax);
        for(int i=n-1;i>=0; i--)
        {
            if(arr[i]>rightmax){
                rightmax=arr[i];
                System.out.println(rightmax);
            }
        }

    }
}
