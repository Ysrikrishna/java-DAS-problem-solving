import java.util.Arrays;

public class AbeforeB {
//    2124
    public static void main(String[] args) {
//        first("aabb");

        System.out.println(checkOrder("aabb"));
    }

    private static void first(String str) {
        String k=str;
        char[] ch=str.toCharArray();

        Arrays.sort(ch);
        String c ="";
        for(int i=0;i<ch.length-1;i++){
             c= c+ ch[i];
        }
//        String c = Arrays.toString(ch);

        if(k.equals(c)){
            System.out.println(true);
        }else {
            System.out.println(false);
        }


    }
    public static boolean checkOrder(String s) {
        boolean seenB = false;

        for (char ch : s.toCharArray()) {
            if (ch == 'b') {
                seenB = true;
            } else if (ch == 'a' && seenB) {
                // 'a' appears after 'b' — invalid
                return false;
            }
        }

        return true;
    }
}
