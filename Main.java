public class Main {
    public static void main(String[] args) {

        Sedan mySedan = new Sedan("Toyota", 60);

        // Overriding
        mySedan.accelerate();

        // Overloading
        mySedan.accelerate(20);

        mySedan.startEngine();
        mySedan.honk();
        mySedan.stop();
    }
}