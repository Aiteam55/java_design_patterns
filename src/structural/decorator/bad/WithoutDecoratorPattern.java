package structural.decorator.bad;

public class WithoutDecoratorPattern {

    static class Coffee {
        public String getDescription() {
            return "Simple Coffee";
        }

        public double getCost() {
            return 2.0;
        }
    }

    static class CoffeeWithMilk extends Coffee {
        @Override
        public String getDescription() {
            return "Simple Coffee + Milk";
        }

        @Override
        public double getCost() {
            return 2.5;
        }
    }

    static class CoffeeWithMilkAndSugar extends Coffee {
        @Override
        public String getDescription() {
            return "Simple Coffee + Milk + Sugar";
        }

        @Override
        public double getCost() {
            return 2.7;
        }
    }

    static void main(String[] args) {
        Coffee coffee1 = new CoffeeWithMilk();
        System.out.println(coffee1.getDescription() + " $" + coffee1.getCost());

        Coffee coffee2 = new CoffeeWithMilkAndSugar();
        System.out.println(coffee2.getDescription() + " $" + coffee2.getCost());
    }
}
