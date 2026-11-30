package control;

public class CreditCardPayment implements PaymentStrategy {
    private final String cardNumber;
    private final String expiryDate;
    private final String cvv;

    public CreditCardPayment(String cardNumber, String expiryDate, String cvv) {
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
        this.cvv = cvv;
    }

    // Check the credit card details
    @Override
    public boolean pay(double amount) {
        return Double.isFinite(amount) && amount > 0
                && cardNumber.matches("[0-9]{16}")
                && expiryDate.matches("(0[1-9]|1[0-2])/[0-9]{2}")
                && cvv.matches("[0-9]{3}");
    }

    @Override
    public String getMethodName() {
        return "Credit Card";
    }
}