public class Milk extends CoffeeDecorator {
    public Milk(Coffee coffee) { super(coffee); }

    @Override
    public String getDescription() { return getWrappedCoffee().getDescription() + ", Milk"; }

    @Override
    public double getCost() { return getWrappedCoffee().getCost() + 25.00; }
}
