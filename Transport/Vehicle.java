package Transport;

public class Vehicle {

    public String name;   // default
    public String model;
    public int noOfTyres;


    public Vehicle(){                  // default ctor
        this.name="";
        this.model="";
        this.noOfTyres=-1;

    }

    Vehicle(String name,String model, int noOfTyres){
        this.name=name;
        this.model=model;
        this.noOfTyres=noOfTyres;

    }
    void startingEngine(){
        System.out.printf("Engine is Starting of %s : %s\n", name ,model);

    }
    void endEngine(){
        System.out.printf("Engine is stoping of %s : %s\n", name ,model);

    }
}
