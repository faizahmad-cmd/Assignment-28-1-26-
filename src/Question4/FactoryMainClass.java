package Question4;

public class FactoryMainClass {

    public static void main(String[] args) {

        Vehicle v1 = VehicleFactoryClass.getVehicle("CAR");
        v1.drive();

        Vehicle v2 = VehicleFactoryClass.getVehicle("BIKE");
        v2.drive();
    }
}
