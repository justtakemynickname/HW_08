package hw_08.decorator;

import hw_08.decorator.beverages.*;
import hw_08.decorator.decorators.*;

public class CafeDemo {
    public static void run() {
        System.out.println("=== Демонстрация паттерна Decorator ===\n");
        
        Beverage beverage1 = new Espresso();
        System.out.println(beverage1.getDescription() + " $" + beverage1.cost());
        
        Beverage beverage2 = new Tea();
        beverage2 = new Milk(beverage2);
        beverage2 = new Sugar(beverage2);
        System.out.println(beverage2.getDescription() + " $" + beverage2.cost());
        
        Beverage beverage3 = new Latte();
        beverage3 = new Milk(beverage3);
        beverage3 = new WhippedCream(beverage3);
        beverage3 = new Vanilla(beverage3);
        System.out.println(beverage3.getDescription() + " $" + beverage3.cost());
        
        Beverage beverage4 = new Mocha();
        beverage4 = new Milk(beverage4);
        beverage4 = new Milk(beverage4);
        beverage4 = new WhippedCream(beverage4);
        beverage4 = new Caramel(beverage4);
        System.out.println(beverage4.getDescription() + " $" + beverage4.cost());
        
        Beverage beverage5 = new Espresso();
        beverage5 = new Sugar(beverage5);
        beverage5 = new Sugar(beverage5);
        beverage5 = new Vanilla(beverage5);
        beverage5 = new Caramel(beverage5);
        beverage5 = new WhippedCream(beverage5);
        System.out.println(beverage5.getDescription() + " $" + beverage5.cost());
        
        System.out.println();
    }
}