package Task2;

public class Main {
    static void main(String[] args) {
        Vehicle vehicle = new Vehicle("Renault",250,5);
        Truck truck = new Truck("Man", 90, 25);

        vehicle.displayInfo();

        truck.displayInfo();
    }
}
