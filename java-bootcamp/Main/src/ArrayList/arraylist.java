package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class arraylist {
    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        ArrayList<Integer> list =new ArrayList<>(1);
////        add
//        list.add(67);
//        list.add(23);
//        list.add(232);
//        list.add(3);
//        list.add(243);
//        list.add(13);
//        list.add(53);
//        list.add(33);
//        list.add(123);
//        list.add(23);
//        list.add(2433);
//        list.add(232);
//        list.add(323);
//        list.add(243);
////update
//        list.set(0,111);
////        remove
//        list.remove(2);
//
//        System.out.println(list);

//        input
        for(int i=0;i<5;i++){
            list.add(in.nextInt());
        }
//        get item at any index
        for (int i=0;i<5;i++){
            System.out.println(list.get(i));//pass index here,list[index]
        }
    }
}
