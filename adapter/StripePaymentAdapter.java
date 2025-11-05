package hw_08.adapter;

public class StripePaymentAdapter implements IPaymentProcessor {
    private StripePaymentService stripeService;
    
    public StripePaymentAdapter(StripePaymentService stripeService) {
        this.stripeService = stripeService;
    }
    
    @Override
    public void processPayment(double amount) {
        stripeService.makeTransaction(amount);
    }
}