package Functioin;

import java.util.Scanner;

public class armstrongnumder {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("enter the no:");
        int num =in.nextInt();
        for(int i=0;i<=num;i++){
            if(Amno(i)){
                System.out.println("the armstrong no"+i );
            }
        }

    }
    static boolean Amno (int n){
        int num =n;
        int sum =0;
        while(n>0){
            int r=n%10;
            sum=sum+r*r*r;
            n=n/10;
        }
        return num==sum;
    }
}
