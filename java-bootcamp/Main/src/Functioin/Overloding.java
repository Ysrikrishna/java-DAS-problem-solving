package Functioin;

import java.util.Arrays;

public class Overloding {
    public static void main(String[] args) {
        fun(67);
        fun("sri krishna");
        fun(1,3);
        fun(1,2,3);
        demo(1,2,3,4,5);//should not be emty
    }



    //    this function overloading the compalir see the argument of same name funs
    static  void fun(int a){
        System.out.println(a);
    }
    static  void fun(String name ){
        System.out.println(name);
    }
    static  void fun(int a,int b){
        System.out.println(a+b);
    }
    static  void fun(int a, int b, int c){
        System.out.println(a+b+c);
    }
    static  void demo(int ...v){
        System.out.println(Arrays.toString(v));
    }
}
