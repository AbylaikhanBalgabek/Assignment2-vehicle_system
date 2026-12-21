/* Driver of a vehicle: stores the name and license number */
public class Driver {
    private String name;
    private String licenseNumber;
    public Driver(String name,String licenseNumber){
        this.name=name;
        this.licenseNumber=licenseNumber;
    }
    public void displayDriverInfo(){
        System.out.println("Driver: " + name + ", License: " + licenseNumber);
    }
}

