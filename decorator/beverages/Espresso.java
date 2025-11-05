package hw_08.decorator.beverages;

import hw_08.decorator.Beverage;

public class Espresso extends Beverage {
    public Espresso() {
        description = "Эспрессо";
    }
    
    @Override
    public double cost() {
        return 1.99;
    }
}