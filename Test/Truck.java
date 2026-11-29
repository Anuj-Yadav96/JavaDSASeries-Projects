package Test;

import Transport.Vehicle;

public class Truck extends Vehicle {
    Truck(){
        super();
        this.name="123";  // yaha accessible hai different package  ka protected data member
    }
}
