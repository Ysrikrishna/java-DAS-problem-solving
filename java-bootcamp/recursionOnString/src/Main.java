package recursionOnString.src;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        SubSeqAscii("","abc");
        System.out.println( SubSeqRet("","abc"));
    }

    static void SubSeq(String p, String up) {
        if (up.isEmpty()) {
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        SubSeq(p + ch, up.substring(1));
        SubSeq(p, up.substring(1));
    }

    static ArrayList<String> SubSeqRet(String p, String up) {
        if (up.isEmpty()) {
           ArrayList<String> list =new ArrayList<>();
           list.add(p);
           return list;
        }
        char ch = up.charAt(0);
        ArrayList<String> left = SubSeqRet(p + ch, up.substring(1));
        ArrayList<String> right =  SubSeqRet(p, up.substring(1));

        left.addAll(right);
        return left;
    }
    static void SubSeqAscii(String p, String up) {
        if (up.isEmpty()) {
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        SubSeqAscii(p + ch, up.substring(1));
        SubSeqAscii(p, up.substring(1));
        SubSeqAscii( p+ (ch+0), up.substring(1));
    }

    public static class permutations {

    }
}