package ua.edu.ucu.apps.orders.payment;

/**
 * Accepts any account that looks like an e-mail address; counts what was charged.
 */
public class PayPalPaymentStrategy implements Payment {
    private final String email;
    private double charged;

    public PayPalPaymentStrategy(String email) {
        this.email = email;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0 || !isValidEmail(email)) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }

    private static boolean isValidEmail(String address) {
        if (address == null || address.isBlank()) {
            return false;
        }
        int at = address.indexOf('@');
        int dot = address.lastIndexOf('.');
        return at > 0 && dot > at + 1 && dot < address.length() - 1 && !address.contains(" ");
    }
}
