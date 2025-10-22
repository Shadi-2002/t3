public class BMW extends Car {

    public BMW() {
        name = "BMW";
    }

    @Override
    void start() {
        System.out.println("The " + name + "  is starting");
    }
}
