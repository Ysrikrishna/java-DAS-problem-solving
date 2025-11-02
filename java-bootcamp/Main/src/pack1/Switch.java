package pack1;

import java.util.Scanner;

public class Switch  {
    public static void main(String[] args) {
       Scanner in =new Scanner(System.in);
//       String fruit =in.next();
//         switch(fruit) {
//            case "mango" -> System.out.println("mango");
//            case "Apple" -> System.out.println("Apple");
//            case "Orange" -> System.out.println("Orange");
//            case "Grapes" -> System.out.println("Grapes");
//            default -> System.out.println("plase enter the valid fruits");
//        }
        //nested switch case
         int empID =in.nextInt();
         String department=in.next();

        switch (empID) {
            case 1 -> System.out.println("sri krishna");
            case 2 -> System.out.println("shiva sai");
            case 3 -> {
                switch (department) {
                    case "IT" -> System.out.println("IT depertment");
                    case "Cse" -> System.out.println("cse depertment");
                    default -> System.out.println("No depertment found");
                }
            }
            default -> System.out.println("Enter the cerrect empID");
        }
    }
}
