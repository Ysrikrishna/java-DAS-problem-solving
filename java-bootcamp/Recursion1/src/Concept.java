package Recursion1.src;

public class Concept {
    public static void main(String[] args) {
        System.out.println(Rev2(1221));
        System.out.println(palin(1221));
    }
//    concept of --n & n-- in return
    static void fun(int n){
        if(n==0){
            return ;
        }
        System.out.println(n);
//        fun(n--); n-- vs --n
        fun(--n);
    }
    static boolean palin(int n){
        return n==Rev2(n);
    }
    static int sum =0;
    static void Reves(int n){
        if(n ==0){
            return ;
        }
        int rem = n%10;
      sum =sum *10 +rem;
        Reves(n/10);
    }

    static int Rev2(int n){
        int digits =(int)(Math.log10(n))+1;
        return helper(n, digits);
    }
    private static int helper(int n,int digits){
       if(n%10 ==n){
           return n;
       }
       int rem =n%10;
       return rem* (int)(Math.pow(10,digits-1))+ helper(n/10,digits-1);
    }
}
