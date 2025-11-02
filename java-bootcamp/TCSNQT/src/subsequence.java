public class subsequence {
    public static void main(String[] args) {
       String  arr1 = "";
       String arr2 ="ahgdc";
        funsub(arr1.length()-1,arr2.length()-1 , arr1,arr2);
    }

    private static void funsub(int i ,int j ,String  arr1 , String arr2) {
        if(i<0){
            System.out.println(true);
            return;
        }
        if(arr1.isEmpty() && arr2.isEmpty()){
            System.out.println(true);
            return ;
        }
        if(j<0){
            System.out.println(false);
            return;
        }
        if(arr1.charAt(i) ==arr2.charAt(j)){
            funsub(i-1,j-1,arr1,arr2);
        }
        else {
            funsub(i,j-1,arr1,arr2);
        }

    }
}
