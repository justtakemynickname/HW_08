package hw_08.decorator.beverages;

import hw_08.decorator.Beverage;

public class Latte extends Beverage {
    public Latte() {
        description = "Латте";
    }
    
    @Override
    public double cost() {
        return 2.89;
    }
}