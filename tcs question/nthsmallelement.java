import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

public class nthsmallelement {
    public static void main(String[] args) {
        int []arr={7,10,4,20,15};
        int k=4;
        bestnthel(0, arr.length, arr,k);

    }

    private static void nthsmall(int[]arr,int n ,int k) {

       Arrays.sort(arr);
        System.out.println(arr[k]);
    }

    private static void bestnthel(int s, int e,int [] arr,int k){
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
       for(int i =s; i<e; i++){
           maxHeap.add(arr[i]);

        if(maxHeap.size()> k){
            maxHeap.poll();
        }
       }
        System.out.println(maxHeap.peek());
    }
}
