package hw_08.decorator.decorators;

import hw_08.decorator.Beverage;
import hw_08.decorator.BeverageDecorator;

public class Vanilla extends BeverageDecorator {
    public Vanilla(Beverage beverage) {
        super(beverage);
    }
    
    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Ваниль";
    }
    
    @Override
    public double cost() {
        return beverage.cost() + 0.60;
    }
}