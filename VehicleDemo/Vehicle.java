public class Vehicle {

    private String brand;
    private String color;
    private int speed;
    private boolean engineRunning;

    public Vehicle() {
        brand = "Unknown";
        color = "Black";
        speed = 0;
        engineRunning = false;
    }

    public Vehicle(String brand, String color) {
        this.brand = brand;
        this.color = color;
        speed = 0;
        engineRunning = false;
    }

    public void startEngine() {
        engineRunning = true;
    }

    public void stopEngine() {
        engineRunning = false;
        speed = 0;
    }

    public void accelerate(int value) {
        if (engineRunning)
            speed += value;
    }

    public void brake(int value) {
        speed -= value;

        if (speed < 0)
            speed = 0;
    }

    public void showStatus() {

        System.out.println("\nVehicle Information");
        System.out.println("--------------------");
        System.out.println("Brand : " + brand);
        System.out.println("Color : " + color);
        System.out.println("Speed : " + speed + " km/h");
        System.out.println("Engine: " + (engineRunning ? "ON" : "OFF"));
    }

}