package Task2;

public class Truck extends Vehicle{
    public Truck(String model, int maxSpeed, int capacity) {
        super(model, maxSpeed, capacity);
    }

    //private double curretLoad = 0;

    public void loadCargo(double weight) {
        //if (curretLoad + weight <= capacity){
        //curretLoad += weight;
        //System.out.println(curretLoad + "yuk elave  olundu");
        System.out.println(weight);
    }

    @Override
    public void displayInfo(){
        super.displayInfo();
    }



}
