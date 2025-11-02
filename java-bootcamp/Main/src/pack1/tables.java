package pack1;

import java.util.Scanner;
class tables {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the  number: ");
        int n= sc.nextInt();
        int i;
        for(i=1;i<=10;i++){
            int num=n*i;
            System.out.println(num);
        }
    }
}