package Recursion1.src;

public class Strings {
    public static void main(String[] args) {
        System.out.println(skipappnotapplestr("bapplceh"));
    }
    static void skipstr(String p ,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }

        char ch= up.charAt(0);
        if(ch=='a'){
            skipstr(p,up.substring(1));
        }else{
            skipstr(p+ch,up.substring(1));
        }
    }

    static String skipstr2(String up){
        if(up.isEmpty()){

            return "";
        }

        char ch= up.charAt(0);
        if(ch=='a'){
           return  skipstr2(up.substring(1));
        }else{
          return ch+ skipstr2(up.substring(1));
        }
    }

    static String skipallstr(String up){
        if(up.isEmpty()){

            return "";
        }


        if(up.startsWith("apple")){
            return  skipallstr(up.substring(5));
        }else{
            return up.charAt(0)+ skipallstr(up.substring(1));
        }
    }

    static String skipappnotapplestr(String up){
        if(up.isEmpty()){

            return "";
        }


        if(up.startsWith("app") && !up.startsWith("apple")){
            return  skipappnotapplestr(up.substring(3));
        }else{
            return up.charAt(0)+ skipappnotapplestr(up.substring(1));
        }
    }

}
