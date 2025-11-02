package Functioin;

public class Shodowing {
    static int x =90;//this will be shodowed at line 7
    public static void main(String[] args) {
        System.out.println(x);
        int x=40;
        System.out.println(x);//40
        fun();
    }
    static void fun(){
        System.out.println(x);//90
    }
}
