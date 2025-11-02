import java.util.HashMap;
import java.util.Map;

public class MinAnagram {
    public static void main(String[] args) {
        HashMap<Character,Integer> map =new HashMap<>();
        String str="aca";
        String Str1="bab";
        int count =0;
        for(char c: str.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);

        }
        for(char c: Str1.toCharArray()){

                map.put(c,map.getOrDefault(c,0)-1);

        }
        for(Map.Entry<Character,Integer> entry: map.entrySet()){
            if(entry.getValue()<0){
                count +=Math.abs(entry.getValue());
            }
        }

//        int steps = 0;
//        for (int value : map.values()) {
//            steps += Math.abs(value);
//        }

        System.out.println(count);
    }
}

