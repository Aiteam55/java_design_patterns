package structural.decorator.good.supplements;

import structural.decorator.good.beverages.Beverage;

public class MilkDecorator extends BeverageDecorator {
    public MilkDecorator(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + " with Milk";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + 0.5;
    }
}
