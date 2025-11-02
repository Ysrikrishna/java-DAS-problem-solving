package pack1;

import java.util.Scanner;

public class Occurrences {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        System.out.println("enter the numder");
        int n= in.nextInt();
        int count=0;
        System.out.println("enter the target no:");
        int tr= in.nextInt();
        while( 0< n){
          int  num= n%10;
          n=n/10;
          if( tr  == num ){
              count++;
            }
        }
        System.out.println(count);
    }
}
