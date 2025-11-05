package hw_08.adapter;

public class StripePaymentService {
    public void makeTransaction(double totalAmount) {
        System.out.println("Выполнение транзакции через Stripe: $" + totalAmount);
    }
}