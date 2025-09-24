package structural.decorator.good.beverages;

public class Coffee implements Beverage {

    public double cost;
    public String description;

    @Override
    public double getCost() {
        this.cost = 2.5;
        return this.cost;
    }

    @Override
    public String getDescription() {
        this.description = "This is a plain coffee";
        return this.description;
    }
}
