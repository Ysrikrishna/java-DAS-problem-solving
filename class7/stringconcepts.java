
public class stringconcepts {
    public static void main(String[] args){
     /*    String str1="abc";
        String str2="abc";
         System.out.println(str1==str3);
        System.out.println(str1 ==str2);
        System.out.println(str1.equals(str2));
        System.out.println(str1.equals(str3));//this equals  keyword will compar the strings
        str2="def";//pointing to differen position   */
      String str2="abc";
      String str3="Abc";
      System.out.println( str2==str3);
      System.out.println(str2.equalsIgnoreCase(str3));
      System.out.println(str2.equals(str3));
      /*String with new keyword */
      String strf4=new String("abc");
      String str="abc";
      System.out.println( str.length());//to seee the string length
      System.out.println(str.isEmpty());//to see the string is empty ro not 
      System.out.println(str.toUpperCase());//print in upper case 
      System.out.println(str.toLowerCase());//print in lower case 
      String s="name";
      String s2="namee";
      String s3="namer";
      System.out.println(s3.startsWith("nam"));
      System.out.println(s2.startsWith("nam"));
    }
    
}
