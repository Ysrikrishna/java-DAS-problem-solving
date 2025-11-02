import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sr=new Scanner(System.in);
        int num =sr.nextInt();
//        for (int i=0;i<=9;i++) {
//            int ans = ZeroCount(num, 0, i);
//            System.out.println(i+"in"+ans);
//        }
        System.out.println(numberOfSteps(123));


    }

    static  void fun(int n){
//        print the n to 1  numders
        if(n==0){
            return;
        }
        System.out.println(n);
        fun(n-1);
    }

    static void funRev(int n){
//        reveres the given numder
        if(n==0){
            return;
        }
        funRev(n-1);
        System.out.println(n);
    }

    static int fact(int n){
       if(n<=1){
           return 1;
       }
       return n * fact(n-1);
    }

    static int sumOfDigit(int n){
        if(n==0){
            return 0;
        }
        return  (n%10) + sumOfDigit(n/10) ;
    }

    static int prod(int n){
        if(n%10 ==n){
            return n;
        }
        return (n%10) * prod(n/10);
    }

    static int ZeroCount(int n , int count ,int item){
       int  d=n%10;
       if(n==0){
           return count;
       }
       if(d==item){
           return ZeroCount(n/10,count+1 ,item);
       }else{
           return ZeroCount(n/10,count ,item);
       }
    }

    static int count=0;
    static int numberOfSteps(int n) {
        if(n==0){
            return count;
        }
        count++;
        if(n%2==0){

            return numberOfSteps(n/2 ) ;


        }else{
            return numberOfSteps(n-1) ;

        }
    }
}