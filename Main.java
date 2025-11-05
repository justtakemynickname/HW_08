package hw_08;

import hw_08.decorator.CafeDemo;
import hw_08.adapter.PaymentDemo;

public class Main {
    public static void main(String[] args) {
        CafeDemo.run();
        System.out.println("=".repeat(50) + "\n");
        PaymentDemo.run();
    }
}