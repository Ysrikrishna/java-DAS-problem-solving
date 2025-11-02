public class stringmethod {
    public static void main(String[] args)
    {

        String name1 = "sir" ;
        String name2="krishan " ;
        System.out.println(name1+" "+name2);//+opractor
        System.out.println(name1.concat(name2));//concat method 
        String name3="sirkrishna";


        String [] namesarray = name3.split( "k");//spliting the string in baseon " "and stored in the array 
        System.out.println(namesarray[0]); 
        System.out.println(namesarray[1]); 
       // System.out.println(namesarray[2]);

        System.out.println(name1.contains("s"));//see if the 's'is in the string are not 
        System.out.println(name3.compareTo(name1)); //compare the to string give the numder see in the (sky table)


        StringBuilder name4=new StringBuilder("sirkrishna");
        name4.append("chaithanaya");
        name4.append("verma");
        System.out.println(name4);
        System.out.println(name4.delete(0, 10)); //delete the string between index values


        StringBuffer str=new StringBuffer("sri");
        str.append(name3);
        str.append(name2);
        System.out.println(str);
        
    }
    
}
