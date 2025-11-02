package Functioin;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println(sum());
        System.out.println(greet());
    }
    static int  sum(){
        Scanner in =new Scanner(System.in);
        System.out.println("Enter the no 1:");
        int num1=in .nextInt();
        System.out.println("Enter the no 2");
        int num2=in.nextInt();
        int sum =num1+num2;
        return sum;
    }
    static String greet(){
        String greeting="how are you";
        return greeting;
    }

}
