package structural.decorator.good;

import structural.decorator.good.beverages.Beverage;
import structural.decorator.good.beverages.Coffee;
import structural.decorator.good.beverages.Tea;
import structural.decorator.good.supplements.MilkDecorator;
import structural.decorator.good.supplements.SugarDecorator;

public class DecoratorMainApp {
    static void main(String[] args) {
        Beverage plainCoffee = new Coffee();
        System.out.println(plainCoffee.getDescription() + " $" + plainCoffee.getCost());
        Beverage coffeeWithMilk = new MilkDecorator(plainCoffee);
        System.out.println(coffeeWithMilk.getDescription() + " $" + coffeeWithMilk.getCost());
        Beverage coffeeWithMilkAndSugar = new SugarDecorator(coffeeWithMilk);
        System.out.println(coffeeWithMilkAndSugar.getDescription() + " $" + coffeeWithMilkAndSugar.getCost());
        Beverage doubleMilkCoffee = new MilkDecorator(coffeeWithMilk);
        System.out.println(doubleMilkCoffee.getDescription() + " $" + doubleMilkCoffee.getCost());

        Beverage plainTea = new Tea();
        System.out.println(plainTea.getDescription() + " $" + plainTea.getCost());
        Beverage teaWithMilk = new MilkDecorator(plainTea);
        System.out.println(teaWithMilk.getDescription() + " $" + teaWithMilk.getCost());
        Beverage teaWithMilkAndSugar = new SugarDecorator(teaWithMilk);
        System.out.println(teaWithMilkAndSugar.getDescription() + " $" + teaWithMilkAndSugar.getCost());
    }
}
