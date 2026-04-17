class SportsCar extends Vehicle implements Automobile {

    public SportsCar(String brand, int speed) {
        super(brand, speed);
    }

    @Override
    public void accelerate() {
        System.out.println("SportsCar accelerating VERY fast!");
    }

    @Override
    void stop() {
        System.out.println("SportsCar stopping.");
    }

    @Override
    void gas() {
        System.out.println("SportsCar using premium fuel.");
    }

    @Override
    public void startEngine() {
        System.out.println("SportsCar engine started.");
    }

    @Override
    public void honk() {
        System.out.println("SportsCar honking loudly!");
    }
}