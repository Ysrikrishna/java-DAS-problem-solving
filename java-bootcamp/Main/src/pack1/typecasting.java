package pack1;

import java.util.Scanner;

public class typecasting {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
//        type conversion
//        float num = input.nextInt();
//        System.out.println(num);
////        type casting
//        int num1 =(int)(67.234f);
//        System.out.println(num1);

//        int  number = 'A';
//        System.out.println(number);
//        System.out.println("नमस्ते");

//        System.out.println(3*5.6);

        byte b=42;
        char c='a';
        short s= 1024;
        int i=50000;
        float f= 5.322f;
        double d= 1.23456;
        double result= (f*b) + (i/c) -(d*s);
//        double= float +int - double
        System.out.println(((f*b) +" "+ (i/c) +" "+(d*s)));
        System.out.println(result);
    }
}
