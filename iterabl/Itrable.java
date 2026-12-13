package iterabl;

import java.util.*;

public class Itrable {

    public static void main(String[] args) {
        List<Integer> lst  = new ArrayList<>();
//        Collection<Integer> lst  = new LinkedList<>();

        lst.add(10);
        lst.add(20);
        lst.add(30);
        lst.add(40);
        lst.add(50);

        Iterator<Integer> itr = lst.iterator();
        while(itr.hasNext()){
            int data = itr.next();
            System.out.println(data);
            if(data == 30){


//                    lst.remove(3); // This provides concurrent modification exception
//                itr.remove(); //Safe Removal
            }


        }

//        String[] students = {"Ab","Cd","ef","gh"};
//        CustomIterable customIterable = new CustomIterable(students);

//        Iterator<String> studentIterator = customIterable.iterator();

//        while(studentIterator.hasNext()) {
//            System.out.println(studentIterator.next());
//        }


//
//        for(String c : customIterable) {
//            System.out.println(c);
//        }


//        for(int c : lst) {
//            System.out.println(c);
//        }

    }
}


//class CustomIterable implements Iterable<String>{
//
//    String[] students ;
//    int size;
//
//    CustomIterable(String[] students){
//        this.students = students;
//        this.size = students.length;
//    }
//
//    @Override
//    public Iterator<String> iterator(){
//        return new CustomIterator();
//    }
//
//    private class CustomIterator implements Iterator<String>{
//
//        int position = 0;
//
//        @Override
//        public boolean hasNext(){
//            return position < size;
//        }
//
//        @Override
//        public String next(){
//            return students[position++];
//        }
//
//    }
//
//
//}


