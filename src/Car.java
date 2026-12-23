/* Car is a Vehicle with doors and a fuel type */
public class Car extends Vehicle {
    private String fuelType;
    private int doors;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.fuelType = fuelType;
        this.doors = doors;
    }

    @Override
    public void startEngine() {
        System.out.println("The " + brand + " car engine is started");
    }

    @Override
    public void stopEngine() {
        System.out.println("The " + brand + " car engine is stopped");
    }
}
