package hw_08.adapter;

public class SquarePaymentAdapter implements IPaymentProcessor {
    private SquarePaymentService squareService;
    
    public SquarePaymentAdapter(SquarePaymentService squareService) {
        this.squareService = squareService;
    }
    
    @Override
    public void processPayment(double amount) {
        squareService.executePayment(amount);
    }
}