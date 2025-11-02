public class longestSentence {
    public static void main(String[] args) {
        Longest("hi i am sri krishna chaithanya varma good to mmet you");
    }

    private static void Longest(String str) {
        String[] words =str.split(" ");
        int max=0;
        String str1 = "";
        for(String word :words){
            int l =word.length();
            if(max<l){
                max=l;
                str1=word;
            }
        }
        System.out.println(str1);
        System.out.println(max);
    }

}
