package Functioin;

import java.util.Arrays;

public class VarAges {
    public static void main(String[] args) {
         fun(1,2,3,4,5,6,7);
    }
//    variable length arguments can take the number of argument
    static void fun(int ...v){
        System.out.println(Arrays.toString(v));
    }
}
