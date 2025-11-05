package hw_08.adapter;

public class PaymentDemo {
    public static void run() {
        System.out.println("=== Демонстрация паттерна Adapter ===\n");
        
        IPaymentProcessor paypalProcessor = new PayPalPaymentProcessor();
        paypalProcessor.processPayment(100.00);
        
        StripePaymentService stripeService = new StripePaymentService();
        IPaymentProcessor stripeProcessor = new StripePaymentAdapter(stripeService);
        stripeProcessor.processPayment(150.00);
        
        SquarePaymentService squareService = new SquarePaymentService();
        IPaymentProcessor squareProcessor = new SquarePaymentAdapter(squareService);
        squareProcessor.processPayment(200.00);
        
        System.out.println("\n--- Тестирование через единый интерфейс ---");
        processOrder(paypalProcessor, 75.50);
        processOrder(stripeProcessor, 120.75);
        processOrder(squareProcessor, 89.99);
        
        System.out.println();
    }
    
    private static void processOrder(IPaymentProcessor processor, double amount) {
        System.out.println("Оформление заказа на сумму: $" + amount);
        processor.processPayment(amount);
        System.out.println("Заказ успешно оплачен\n");
    }
}