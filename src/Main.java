public class Main {
    public static void main(String[] args) {

        Car car = new Car("Toyota", 2023, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2022, false);
        Truck truck = new Truck("Volvo", 2021, 15.5, 3);

        Driver d1 = new Driver("Amina", "KZ12345");
        Driver d2 = new Driver("Arman", "KZ67890");
// Assign drivers to vehicles
        car.setDriver(d1);
        motorcycle.setDriver(d2);
        truck.setDriver(d1);

        Vehicle[] vehicles = {car, motorcycle, truck};
// Process all vehicles
        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            v.stopEngine();

            if (v.getDriver() != null) {
                v.getDriver().displayDriverInfo();
            }

            System.out.println("--------------------");
        }
    }
}