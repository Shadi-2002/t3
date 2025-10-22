public class AUDI extends Car {

    public AUDI() {
        this.name = "AUDI";
    }
    @Override
    void start() {
        System.out.println("The " + name + "  is cooling down");
    }
}

