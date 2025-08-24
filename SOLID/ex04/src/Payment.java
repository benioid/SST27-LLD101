public class Payment {
    private PaymentProcessor paymentProcessor;
    private double amount;
    
    public Payment(PaymentProcessor paymentProcessor, double amount) {
        this.paymentProcessor = paymentProcessor;
        this.amount = amount;
    }
    
    public String processPayment() {
        return paymentProcessor.process(amount);
    }
}