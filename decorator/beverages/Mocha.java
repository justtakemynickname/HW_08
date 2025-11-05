package hw_08.decorator.beverages;

import hw_08.decorator.Beverage;

public class Mocha extends Beverage {
    public Mocha() {
        description = "Мокка";
    }
    
    @Override
    public double cost() {
        return 3.29;
    }
}