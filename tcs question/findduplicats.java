import java.util.HashMap;

public class findduplicats {
    public static void main(String[] args) {
        int[] arr ={1,2,3,3};
        goodapproch(arr);
    }
   public static void goodapproch(int []arr){
        HashMap<Integer,Integer> map = new HashMap<>();

       for (int num : arr) {
           // If num already exists, increment its count; otherwise, set to 1
           map.put(num, map.getOrDefault(num, 0) + 1);
       }
        for( HashMap.Entry<Integer, Integer> entry : map.entrySet()){
            if(entry.getValue()==1){
                System.out.println(entry.getKey());

            }
        }
    }
}
