import java.util.Scanner;

public class ProfitBySall {
    public static void main(String[] args) {

        int [] arr={7,1,5,3,6,4};
        int profit =0;
        int min =arr[0];
        for(int i=1;i< arr.length;i++){
            int Pofitcount = arr[i]-min;

            profit= Math.max(Pofitcount,profit);
            min=Math.min(min,arr[i]);
        }
        System.out.println(profit);
    }
}
