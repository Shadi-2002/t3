public class Car {

    String name;
    public Car() {
        name = "Generic Car";
    }
    void start() {
        System.out.println("Generic car takes longer to start");
    }

    void start(String start) {
        System.out.println("The " + name + " is "  + start);
    }
}
