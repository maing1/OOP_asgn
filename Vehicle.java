abstract class Vehicle {
    //Attriibutes
    public String brand;
    public int speed;

    public Vehicle(String brand, int speed) {

        this.brand = brand;
        this.speed = speed;
    }

    // Abstract methods
    abstract void accelerate();
    abstract void stop();
    abstract void gas();
}