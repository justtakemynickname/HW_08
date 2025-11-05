package hw_08.decorator.decorators;

import hw_08.decorator.Beverage;
import hw_08.decorator.BeverageDecorator;

public class Caramel extends BeverageDecorator {
    public Caramel(Beverage beverage) {
        super(beverage);
    }
    
    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Карамель";
    }
    
    @Override
    public double cost() {
        return beverage.cost() + 0.65;
    }
}