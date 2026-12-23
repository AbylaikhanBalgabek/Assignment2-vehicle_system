/* Truck is a Vehicle with a load capacity and a number of axles */
public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println("The " + brand + " truck engine is started");
    }

    @Override
    public void stopEngine() {
        System.out.println("The " + brand + " truck engine is stopped");
    }
}
