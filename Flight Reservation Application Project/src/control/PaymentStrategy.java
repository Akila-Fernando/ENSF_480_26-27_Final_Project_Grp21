package control;

public interface PaymentStrategy {
    boolean pay(double amount);

    String getMethodName();
}