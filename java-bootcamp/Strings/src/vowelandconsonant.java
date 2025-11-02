import java.util.Scanner;

public class vowelandconsonant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine().toLowerCase();

//        char ch = str.charAt(0);
        ans(str);
        System.out.println(countv);
        System.out.println(countc);
    }

    public static int countv = 0;
    public static int countc = 0;

    private static void ans(String str) {
        if (str.isEmpty()) {
            return;
        }
        char ch = str.charAt(0);
        if (Character.isLetter(ch)) {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                countv += 1;
            } else {
                countc += 1;
            }
        }
        ans(str.substring(1));
    }


}
