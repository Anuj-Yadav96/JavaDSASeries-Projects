package Lec17ObjectCreation;

public class Student {
    // constructor ka kam
    // jab student class ka ek object bnega to ye ctor call hoga
    // ctor ka ka kaam hai kisi objects ke attributes ko set karna


    // attributes
    public int id;
    public int age;
    public String name;
    public int nos;

    // Default ctor // attr.->>garbage
    public Student(){
        System.out.println("Student Default ctor is called ");
    }
    // parameterised ctor
    public Student(int id,int age,String name,int nos){
        System.out.println("Student parameterise dctor is called ");
        this.id=id;
        this.age=age;
        this.name=name;
        this.nos=nos;
    }
    // Copy ctor
    public Student(Student srcobj){ // srcobj --> A
        System.out.println("Student copyt ctor is called ");
        this.id=srcobj.id;  // yaha this signifies that ye B hai
        this.age=srcobj.age;
        this.name=srcobj.name;
        this.nos=srcobj.nos;
    }

    //methods or behaviours
    public void study(){
        System.out.println(name+" Studying");
    }
    public void sleep(){
        System.out.println(name+" sleeping");
    }
    public void bunk(){
        System.out.println(name+" bunking");
    }


}
