package Generics;

import java.util.ArrayList;
import java.util.List;

public class WldCards {

    public static void main(String[] args) {
//    print("Hello", 'J');

        Dog d = new Dog();
        Animal a =d;


//        List<Dog> dogs = new ArrayList<>();
//        List<Animal> animals = (Animal) dogs;
//
//          Dog[] dg = new Dog[10];
//          Animal[] an = dg;
//
//          an[0] = new Dog();
//          an[1] = new Dog();
//          an[2] = new Animal();
            List<Dog> dogs  = new ArrayList<>();
            List<Animal> animals = new ArrayList<>();
            animals.add(new Animal());
            animals.add(new Animal());

            List<Integer> integers = new ArrayList<>();
            dogs.add(new Dog());
            dogs.add(new Dog());
            dogs.add(new Dog());

            fun(animals);

    }

    public static <T extends Dog &  Test,R> void print(List<T>  str , List<R> chr){
        System.out.println("The values are : " + str + chr);
    }

//    public static void fun(List<? extends Animal> lst){
//
//
//        for( Animal d : lst){
//            d.print();
//        }
//
//    }

    public static void fun(List<? super Animal> lst){

        lst.add(new Dog());



//
//        for( Animal d : lst){
//            d.print();
//        }

    }



}


interface Test{
}


//class Lst{
//    public void print(List<String> str){}
//    public void print(List<Integer> number){}
//}



class Animal{
  void print(){
      System.out.println("This is animal class");
  }
}

class Dog extends Animal{
    @Override
    void print(){
        System.out.println("This is dog class");
    }

    void bark(){
        System.out.println("This is a bark function");
    }
}


