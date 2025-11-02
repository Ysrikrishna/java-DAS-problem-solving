package pack1;

import java.util.Scanner;

public class Reverse {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        int rnum =0;
        int num = in.nextInt();
        while(num>0){
           int n =num%10;
           rnum = rnum*10+n;
           num=num/10;
        }
        System.out.println(rnum);
    }
}
