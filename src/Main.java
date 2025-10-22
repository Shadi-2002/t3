public class Main {
    public static void main(String[]args) {

        System.out.println("\t");
        System.out.println("Welcome to the Program!");
        System.out.println("\t");

        Car c = new Car();
        c.start();
        c.start("Slow");
        System.out.println("--------------");

        Car c1 = new BMW();
        c1.start();
        c1.start("Lightning fast");

        System.out.println("--------------");

        Car c2 = new AUDI();
        c2.start();
        c2.start("Very fast");


    }
}
