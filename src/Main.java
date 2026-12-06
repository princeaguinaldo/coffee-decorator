public class Main {
    public static void main(String[] args) {
        print(new BlackCoffee());
        print(new Milk(new BlackCoffee()));
        print(new CaramelSyrup(new Milk(new BlackCoffee())));
        print(new CaramelSyrup(new CaramelSyrup(new BlackCoffee())));
    }

    private static void print(Coffee c) {
        System.out.printf("%s = ₱ %.2f%n", c.getDescription(), c.getCost());
    }
}
