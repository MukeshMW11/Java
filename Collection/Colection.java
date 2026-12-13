package Collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

public class Colection {
    public static void main(String[] args) {
        Collection<Integer> collection = new LinkedList<>();
        collection.add(10);
        collection.add(20);
        collection.add(30);

//        System.out.println(collection.size());
//        System.out.println(collection.isEmpty());
//        System.out.println(collection.contains(40));
//        Object[] arr = collection.toArray();
//
//        Integer[] intArr = collection.toArray(new Integer[0]);

        List<Integer> containArr = List.of(1,2,3,4,5);

//        System.out.println(collection.remove(40));
//        System.out.println(collection.containsAll(containArr));
//        System.out.println(collection.addAll(containArr));
//        System.out.println(collection);
//        System.out.println(collection.retainAll(containArr));
//        System.out.println(collection);
//        System.out.println(collection.removeAll(containArr));
//        System.out.println(collection);
        collection.clear();
        System.out.println(collection);

    }
}
