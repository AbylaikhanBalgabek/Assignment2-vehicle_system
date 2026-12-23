/* Main program: creates vehicles and drivers, then processes them in a loop */
public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Kawasaki", 2025, true);
        Truck truck = new Truck("Volvo", 2018, 12.5, 3);
        Driver driver1 = new Driver("Ali", "AB782209");
        Driver driver2 = new Driver("Maksat", "GF738920");
        car.setDriver(driver1);
        motorcycle.setDriver(driver1);
        truck.setDriver(driver2);
        Vehicle[] vehicles = {car, motorcycle, truck};
        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
        }

        for (Vehicle v : vehicles) {
            v.displayDriver();
        }
    }
}
