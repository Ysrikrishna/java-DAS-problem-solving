import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;

public class duplicateInStr {
    public static void main(String[] args) {
        String str="geeksforgeeks";
        LinkedHashMap<Character,Integer> map =new LinkedHashMap<>();
        for(char c: str.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);

        }
        for(Map.Entry<Character,Integer> entry : map.entrySet()){
            if(entry.getValue()>1){
                System.out.println(entry.getKey()+" :" +entry.getValue());
            }
        }
    }
}
