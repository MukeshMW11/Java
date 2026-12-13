package List;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Lst {
    public static void main(String[] args) {
        List<Integer> lst  = new ArrayList<>();
        lst.add(10);
        lst.add(20);
        lst.add(30);



        lst.set(1,200);


//        lst.addAll(1, List.of(1,2,3,5));
//        lst.remove(4);
//        System.out.println(lst);
//        System.out.println(lst.lastIndexOf(2));
//        System.out.println(lst.indexOf(5));

//        ListIterator<Integer> listIterator  = lst.listIterator(2);
//
//        while(listIterator.hasPrevious()){
//            System.out.println(listIterator.previous());
//        }


//        List<Integer> immutablelList = List.of(1,3,5,6);
        List<Integer> immutablelList =List.copyOf(lst);
        immutablelList.add(200);
    }
}
