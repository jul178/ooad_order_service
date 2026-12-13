package ua.edu.ucu.apps.orders.payment;

/**
 * Accepts a 16-digit card number (spaces allowed) that passes the Luhn check; counts what was charged.
 */
public class CreditCardPaymentStrategy implements Payment {
    private static final int CARD_LENGTH = 16;
    private static final int RADIX = 10;
    private static final int LUHN_MAX_DIGIT = 9;

    private final String cardNumber;
    private double charged;

    public CreditCardPaymentStrategy(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0 || !isValidCard(cardNumber)) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }

    private static boolean isValidCard(String raw) {
        if (raw == null) {
            return false;
        }
        String digits = raw.replace(" ", "");
        if (digits.length() != CARD_LENGTH) {
            return false;
        }
        int sum = 0;
        boolean alternate = false;
        for (int i = digits.length() - 1; i >= 0; i--) {
            char ch = digits.charAt(i);
            if (!Character.isDigit(ch)) {
                return false;
            }
            int digit = ch - '0';
            if (alternate) {
                digit *= 2;
                if (digit > LUHN_MAX_DIGIT) {
                    digit -= LUHN_MAX_DIGIT;
                }
            }
            sum += digit;
            alternate = !alternate;
        }
        return sum % RADIX == 0;
    }
}
