package ua.edu.ucu.apps.orders.mail;

/** Birthday greeting letter template. */
public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String body = MailTemplate.greeting(client)
                + "\nWishing you a wonderful birthday from our flower shop!";
        return new Mail(client.getEmail(), "Happy birthday!", body);
    }
}
