public class PaymentService {
    public String pay(Payment payment) {
        return payment.processPayment();
    }
}