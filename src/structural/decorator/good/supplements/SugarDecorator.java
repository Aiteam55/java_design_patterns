package structural.decorator.good.supplements;

import structural.decorator.good.beverages.Beverage;

public class SugarDecorator extends BeverageDecorator{
    public SugarDecorator(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + " with Sugar";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + 0.2;
    }
}
