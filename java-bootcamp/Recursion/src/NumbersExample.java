public class NumbersExample {
    public static void main(String[] args) {
        // write a function takes in a number and prints it
        // print first % numbers:1 2 3 4 5
        print(5);

    }
    static void print(int n){
        if(n ==1){
            System.out.println(n);
            return;
        }


        print(n-1);
        System.out.println(n);

    }

}
