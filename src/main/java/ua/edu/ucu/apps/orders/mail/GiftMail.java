package ua.edu.ucu.apps.orders.mail;

/** Gift offer letter template tailored to client age. */
public class GiftMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String gift = client.getAge() >= MailTemplate.ADULT_AGE
                ? "a complimentary bottle of wine"
                : "a complimentary box of chocolates";
        String body = MailTemplate.greeting(client)
                + "\nAs a thank-you, enjoy " + gift + " with your next bouquet!";
        return new Mail(client.getEmail(), "A gift for you", body);
    }
}
