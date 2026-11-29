package Polymorphism;

public class Main {
    static void main() {
//        Calculator  c=new Calculator();
//        System.out.println(c.add(2,3));
//        System.out.println(c.add(2,3,4));
//        System.out.println(c.add(2,3,4,5.6));

        // Runtime polymorphism
        // Upcasting
        Circle c =new Circle();
        doDrawingStuff(c);
        Rectangle r=new Rectangle();
        doDrawingStuff(r);
        Shape s=new Shape();
        doDrawingStuff(s);

//        // DownCasting
//        Circle c=new Circle();
//        doDrawingStuff(c);


    }

    public static void doDrawingStuff(Shape s){
        s.draw(); // polymorphic
        Circle c=(Circle)s; // DownCasting
        c.personal();

    }

}
