import java.util.ArrayList;

public class operaters {
    public static void main(String[] args) {
        System.out.println('a'+'b');
        System.out.println("a"+"b");
        System.out.println((char)('a'+3));

       // integer will be converted to Integer that will call toString()
        // this is same after a few steps : "a" + "1"
        System.out.println("a"+1);


        System.out.println("Kunal" + new ArrayList<>());
        System.out.println("kunal" + new Integer(56));
        String ans = new Integer(56) +""+new ArrayList<>();
        System.out.println(ans);
    }
}
