package hw_08.decorator.beverages;

import hw_08.decorator.Beverage;

public class Tea extends Beverage {
    public Tea() {
        description = "Чай";
    }
    
    @Override
    public double cost() {
        return 1.49;
    }
}