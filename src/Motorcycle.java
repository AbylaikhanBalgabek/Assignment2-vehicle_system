public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println("The " + brand + " motorcycle engine is started");
    }

    @Override
    public void stopEngine() {
        System.out.println("The " + brand + " motorcycle engine is stopped");
    }
}
