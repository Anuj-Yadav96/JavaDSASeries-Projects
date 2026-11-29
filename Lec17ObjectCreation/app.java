package Lec17ObjectCreation;

public class app {
    public static void main(String[] args){
//        Student A=new Student();
//        A.id=14;
//        A.age=21;
//        A.nos=5;
//        A.name="Rahul";
//        System.out.println(A.id);
//        System.out.println(A.name);
//        System.out.println(A.nos);
//        System.out.println(A.age);
//
//        A.bunk();
//        A.study();
//        A.sleep();


        // parameterized ctot
        Student A=new Student(1,12,"rahul",3);
        System.out.println(A.id);
        System.out.println(A.name);
        System.out.println(A.nos);
        System.out.println(A.age);

        A.bunk();
        A.study();
        A.sleep();

        Student B=new Student(2,13,"anuj",3);
        Student C=new Student(3,12,"raj",3);
        Student D=new Student(4,14,"aman",3);
        Student E=new Student(5,15,"harsh",3);

        // Copy cctor
//        Student B=new Student(A);
//                System.out.println(A.id);
//        System.out.println(B.name);
//        System.out.println(B.nos);
//        System.out.println(B.age);
//
//        B.bunk();
//        B.study();
//        B.sleep();
//
//

    }


}
