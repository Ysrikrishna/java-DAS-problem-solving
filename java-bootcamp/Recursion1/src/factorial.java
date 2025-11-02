package Recursion1.src;

public class factorial {
    public static void main(String[] args) {
        System.out.println(prodect(83));

    }

     static int fact(int n) {
        int sum = 0;
        if (n<=1) {
            return 1;
        }
        sum = n * fact(n - 1);

        return sum;
    }
    static int sum(int n) {

        if (n<=1) {
            return 1;
        }

        return n + sum(n - 1);
    }

    static int sumDigits (int n){
        int sum =0;
        if(n==0){
            return 0;
        }

        sum =n%10+sumDigits(n/10);
        return sum;

    }

    static int prodect (int n){
        int sum =0;
        if(n%10 ==n){
            return n;
        }

        sum =n%10*prodect(n/10);
        return sum;

    }
}
