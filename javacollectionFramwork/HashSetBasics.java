package javacollectionFramwork;

import java.util.HashSet;

public class HashSetBasics {
    static void main() {

        HashSet<StudentHashcode> set=new HashSet<>();
        StudentHashcode s1=new StudentHashcode(1,"Anuj");
        StudentHashcode s2=new StudentHashcode(1,"Anuj");
        StudentHashcode s3=new StudentHashcode(1,"Anuj");
        set.add(s1);
        set.add(s2);
        set.add(s3);
        System.out.println(set);

//        Set<Integer> set1=new HashSet<>();
//        Set<Integer> set2=new HashSet<>();
//        set1.add(1);
//        set1.add(2);
//        set1.add(3);
//        set1.add(4);
//
//        set2.add(3);
//        set2.add(4);
//        set2.add(5);
//        set2.add(6);
//
//        System.out.println(set1);
//        set1.retainAll(set2);
//        System.out.println(set1);
//        System.out.println(set2);
//        System.out.println(set2.containsAll(set1));


//        Set<Integer> st=new LinkedHashSet<>(); // ye order matter karega jis order me insert karoge
//        st.add(40);
//        st.add(10);
//        st.add(10);
//        st.add(10);
//        st.add(10);
//        st.add(20);
//        st.add(20);
//        st.add(30);
//        System.out.println(st);


//        Set<Integer> st=new TreeSet<>();  // sorted order me  kar deta hai  ye
//        st.add(40);
//        st.add(10);
//        st.add(10);
//        st.add(10);
//        st.add(10);
//        st.add(10);
//        st.add(20);
//        st.add(20);
//        st.add(30);
//        System.out.println(st);
//

    }
}
