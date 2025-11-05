package hw_08.decorator.decorators;

import hw_08.decorator.Beverage;
import hw_08.decorator.BeverageDecorator;

public class WhippedCream extends BeverageDecorator {
    public WhippedCream(Beverage beverage) {
        super(beverage);
    }
    
    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Взбитые сливки";
    }
    
    @Override
    public double cost() {
        return beverage.cost() + 0.70;
    }
}