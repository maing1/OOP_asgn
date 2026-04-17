class Sedan extends Vehicle implements Automobile {

    public Sedan(String brand, int speed) {
        super(brand, speed);
    }

    @Override
    public void accelerate() {
        System.out.println("Sedan accelerating smoothly.");
    }

    // Method Overloading
    public void accelerate(int increment) {
        speed += increment;
        System.out.println("Sedan accelerated by " + increment + " km/h.");
    }

    @Override
    void stop() {
        System.out.println("Sedan stopping.");
    }

    @Override
    void gas() {
        System.out.println("Sedan using petrol.");
    }

    @Override
    public void startEngine() {
        System.out.println("Sedan engine started.");
    }

    @Override
    public void honk() {
        System.out.println("Sedan honking.");
    }
}