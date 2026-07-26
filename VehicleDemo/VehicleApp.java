public class VehicleApp {

    public static void main(String[] args) {

        Vehicle car = new Vehicle("Toyota", "White");

        car.startEngine();
        car.accelerate(40);
        car.accelerate(20);
        car.brake(15);

        car.showStatus();

        car.stopEngine();

        car.showStatus();

    }

}