public class Main {
    public static void main(String[] args) {
         //how to create the string in java
        String a="kunal";
        System.out.println(a);
        String b="kunal";
        //concept 1.string pool ,2.immutablity of string

        /*compartion of the string
        * method 1 == operater compar the variables
        * method 2 ==.equals  compar the values
        * */

        b="sri krishna";
        System.out.println(a==b);

        System.out.println(a.equals(b));

       /*
       * creating the string outside of the string pool
       * the string pool is the memeory place of the string
       * at which immutablity is in string pool
        */
        String name1 =new String("kunal");
        String name2 =new String("kunal");

        System.out.println(name1 ==name2);
        System.out.println(name1.equals(name2));
        System.out.println(name1.charAt(0));



    }
}