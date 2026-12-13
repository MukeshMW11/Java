package SetHash;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class SetHashMap {
    public static void main(String[] args) {
        Set<String> nameSet  = new HashSet<>();
        nameSet.add("Roman");
        nameSet.add("Neon");
        nameSet.add("Garry");


//        System.out.println(nameSet.contains("Neon"));

        Map<Number, String> studentMap =  new HashMap<>();
        studentMap.put(101, "Garry");
        studentMap.put(102, "Larry");
        studentMap.put(104, "Tom");


        System.out.println(studentMap.containsKey(101));
        System.out.println(studentMap.containsValue("Light"));

    }
}
