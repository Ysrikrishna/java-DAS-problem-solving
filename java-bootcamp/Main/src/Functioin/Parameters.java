package Functioin;

public class Parameters {
    public static void main(String[] args) {
        System.out.println(sum(2,5));

        String greet = greeting("sri krishna");
        System.out.println(greet);
    }

    private static String greeting(String name) {
        String message= "Hello " + name;
        return message;
    }

    static int sum(int a,int b){
        int sum =a+b;
        return sum;
    }
}
