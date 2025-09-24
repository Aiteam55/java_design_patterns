package structural.decorator.good.beverages;

public class Tea implements Beverage{
    public double cost;
    public String description;

    @Override
    public double getCost() {
        this.cost = 1.5;
        return this.cost;
    }

    @Override
    public String getDescription() {
        this.description = "This is a plain tea";
        return this.description;
    }
}
