package control;

public class PayPalPayment implements PaymentStrategy {
    private final String email;
    private final boolean approved;

    public PayPalPayment(String email, boolean approved) {
        this.email = email;
        this.approved = approved;
    }

    // Check the account and payment approval
    @Override
    public boolean pay(double amount) {
        return Double.isFinite(amount) && amount > 0
                && email.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")
                && approved;
    }

    @Override
    public String getMethodName() {
        return "PayPal";
    }
}