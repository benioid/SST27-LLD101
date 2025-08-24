public class EmailService {
    private EmailClient emailClient;

    public EmailService(EmailClient emailClient) {
        this.emailClient = emailClient;
    }

    public void sendConfirmation(String customerEmail, double total) {
        emailClient.send(customerEmail, "Thanks! Your total is " + total);
    }
}