package javacollectionFramwork;

import java.util.*;

public class Main {
    static void main() {
        Integer [] arr={5,1,7,2,8,4};
        Arrays.sort(arr,new ReverseComparator());
        for (int i: arr){
            System.out.print(i+" ");
        }






//        List<Student> students=new ArrayList<>();
//        students.add(new Student(19,"Vipul",68));
//        students.add(new Student(23,"Love",87));
//        students.add(new Student(23,"Ankit",55));
//        students.add(new Student(7,"Billu",13));
//        System.out.println(students);
//
//        Collections.sort(students, new Comparator<Student>() {
//            @Override
//            public int compare(Student o1, Student o2) {
//                return o1.weight-o2.weight;
//            }
//        });  // Or niche wala bhi sahi hai tarika

        //Collections.sort(students,new WeightComparator());  // qki Weightcomprator class bna rakhi hai pahle hi
        //System.out.println(students);



        // Lamda expression

        //Collections.sort(students,(o1,o2) ->  o1.weight-o2.weight);

        // comparing
        // then comparing





//        List<Integer> list=new ArrayList<>();
//        list.add(15);
//        list.add(8);
//        list.add(2);
//        list.add(90);
//        System.out.println(list);
//
//        Collections.sort(list);
//        System.out.println(list);



    }
}
