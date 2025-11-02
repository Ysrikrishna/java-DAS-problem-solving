package recursionOnString.src;

public class Dice {
    public static void main(String[] args) {
        dice("" ,4);
    }
    static void dice(String p ,int taeget ){
        if(taeget ==0){
            System.out.println(p);
            return ;
        }
        for(int i=1;i<=taeget;i++){
            dice(p+i,taeget-i);
        }
    }
}
