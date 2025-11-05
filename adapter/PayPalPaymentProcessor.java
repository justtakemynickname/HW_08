package hw_08.adapter;

public class PayPalPaymentProcessor implements IPaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("Обработка платежа через PayPal: $" + amount);
    }
}