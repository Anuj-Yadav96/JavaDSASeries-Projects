package Transport;

public class MotorCycle extends Vehicle {
    public String handleBarStyle;
    public String suspensionType;

    MotorCycle(String name,String model,int noofTyres, String handleBarStyle ,String suspensionType){
        super(name,model,noofTyres);
        this.handleBarStyle=handleBarStyle;
        this.suspensionType=suspensionType;
    }
    public void wheelie(){
        System.out.println("motorcycle is doing wheelie !   "+name);
    }

}
