import java.util.Arrays;

public class flipBit {
    public static void main(String[] args) {
        String str ="111101";
        String str1="010101";
//        int count =0;
//        for(int i=0;i<str.length()-1;i+=2){
//            if(str.charAt(i) == str.charAt(i+1)){
//                count +=1;
//            }
//        }
//        System.out.println(count );

//        approch2(str,'1');
        approch3(str,'0');
    }

    private static void approch3(String str  ,char ch) {
        int count =0;
        for(int i=0; i<str.length();i++){

            if(!(ch==str.charAt(i))){
                count+=1;
            }
            if(ch == '1'){
                ch='0';
            }else{
                ch='1';
            }
        }
        System.out.println(count);
    }

//    private static void approch2(String str , char ex) {
//        int count =0;
//        for(int i =0;i<str.length()-1;i+=2){
//            if(!(str.charAt(i)==ex && !(str.charAt(i+1)==ex))){
//                count +=1;
//            }
//        }
//        System.out.println(count);
//    }



//

}
