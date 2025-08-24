

public class Demo01 {
    public static void main(String[] args) {
        TaxCalculator taxCalculator = new TaxCalculator();
        EmailClient emailClient = new EmailClient();
        EmailService emailService = new EmailService(emailClient);
        OrderRepository orderRepository = new OrderRepository();
        
        OrderService orderService = new OrderService(taxCalculator, emailService, orderRepository);
        orderService.checkout("a@shop.com", 100.0);
    }
}
