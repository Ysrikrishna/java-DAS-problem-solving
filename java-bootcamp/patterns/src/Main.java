public class Main {
    public static void main(String[] args) {
     pattern28(4);

    }
    static void pattern1(int n){
        for (int i=0;i<n;i++){
             for(int j=0;j<i+1 ;j++){
                 System.out.print("* ");
             }
            System.out.println();
        }
    }
    static void pattern2(int n){
        for (int i=0;i<n;i++){
            for(int j=0;j<n ;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void pattern3(int n){
        for (int i=0;i<n;i++){
            for(int j=0;j<n-i ;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void pattern4(int n){
        for (int i=0;i<n;i++){
            for(int j=0;j<i+1 ;j++){
                System.out.print(j+1);
            }
            System.out.println();
        }
    }
    static  void pattern5(int n){
        for(int i=0 ;i<2*n;i++){
            int c = i >n ? 2*n-i : i ;
            for(int col=0;col < c ;col ++){
                System.out.print("* ");
            }
            System.out.println();
        }

    }
    static  void pattern28(int n) {
        for (int i = 0; i < 2 * n; i++) {
            int c = i > n ? 2 * n - i : i;
            int noofSpaces = n - c;
            for (int s = 0; s < noofSpaces; s++) {
                System.out.print(" ");
            }
            for (int col = 0; col < c; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

}