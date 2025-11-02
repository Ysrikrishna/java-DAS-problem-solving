public class balanceString {
    public static void main(String[] args) {
        String str="RLRRLLRLRL";
        int count =0;
        int balance=0;
        for(char c : str.toCharArray()){
            if(c =='L'){
                balance++;
            }else if(c =='R'){
                balance--;
            }
            if(balance ==0){
                count++;
            }
        }
        System.out.println(count);
    }
}
