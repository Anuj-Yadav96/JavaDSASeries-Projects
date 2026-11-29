package javacollectionFramwork;

import java.util.*;

public class BasicL23List {
    static void main() {
        // list or collection-> interface hai
        List<Integer> list=new ArrayList<>();
        //List<Integer> list1=new ArrayList<>();
        // concrete class
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println(list);
        list.add(40);
        System.out.println(list);
        list.remove(0);
        System.out.println(list);

        List<Integer> list2=new ArrayList<>();
        list2.add(101);
        list2.add(102);
        list2.add(20);

        list.addAll(list2);
        System.out.println(list);
        list.removeAll(list2);
        System.out.println(list);

        System.out.println(list.size());
        System.out.println("printing list2: "+list2);

        list2.clear();
        System.out.println(list2.size());
        System.out.println(list2);
        // i want to traverse list using iterator

        Iterator<Integer> iterator=list.iterator();
        while(iterator.hasNext()){
            System.out.println("element :"+iterator.next());


        }

        List<Integer> list3=new ArrayList<>();

        list3.add(11);
        list3.add(12);
        list3.add(14);

        System.out.println(    list3.get(1));
        System.out.println("before set : "+ list3);
        list3.set(0,100);
        System.out.println("after set "+list3);


        // toArray
        Object[] arr=list3.toArray();
        for(Object num:arr){
            System.out.println(num);

        }

        // contains
        System.out.println(list.contains(30));

        list.add(12);
        list.add(6);
        System.out.println("printing list :"+list);
        ///  sort arraylist
        Collections.sort(list);
        System.out.println(list);



    }
}
