public class Demo04 {
    public static void main(String[] args) {
        PaymentProcessor upiProcessor = new UPIPaymentProcessor();
        Payment payment = new Payment(upiProcessor, 499);
        PaymentService paymentService = new PaymentService();
        System.out.println(paymentService.pay(payment));
    }
}
