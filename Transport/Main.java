package Transport;

public class Main {
    static void main(String[] args) {
        Car c=new Car("Maruti","800",4,5,"auto");
        c.startingEngine();
        c.startAC();
        c.endEngine();
        System.out.println(c.name);
//        MotorCycle m=new MotorCycle("Splendor","XLine",2,"U","soft");
//        m.startingEngine();
//        m.wheelie();
//        m.endEngine();

    }
}
