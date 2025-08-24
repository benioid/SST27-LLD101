public class OrderService {
    private TaxCalculator taxCalculator;
    private EmailService emailService;
    private OrderRepository orderRepository;

    public OrderService(TaxCalculator taxCalculator, EmailService emailService, OrderRepository orderRepository) {
        this.taxCalculator = taxCalculator;
        this.emailService = emailService;
        this.orderRepository = orderRepository;
    }

    public void checkout(String customerEmail, double subtotal) {
        double total = taxCalculator.calculateTotal(subtotal);
        emailService.sendConfirmation(customerEmail, total);
        orderRepository.save();
    }
}