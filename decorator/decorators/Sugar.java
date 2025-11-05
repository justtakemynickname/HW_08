package hw_08.decorator.decorators;

import hw_08.decorator.Beverage;
import hw_08.decorator.BeverageDecorator;

public class Sugar extends BeverageDecorator {
    public Sugar(Beverage beverage) {
        super(beverage);
    }
    
    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Сахар";
    }
    
    @Override
    public double cost() {
        return beverage.cost() + 0.20;
    }
}