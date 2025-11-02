public class Fibo {
    public static void main(String[] args) {
//        System.out.println(fibo(4));
        System.out.println(fiboFormula(58));
    }
    static int fibo(int n){
        // base condition
        if(n<2){
            return n;
        }
       return fibo(n-1) +fibo(n-2);
    }
    static int fiboFormula(int n){
        return (int)((Math.pow(((1+ Math.sqrt(5))/2) , n) - Math.pow(((1 - Math.sqrt(5))/2) , n)) /Math.sqrt(5));
//        return  (int)(Math.pow(((1+ Math.sqrt(5))/2) , n));
    }
}
