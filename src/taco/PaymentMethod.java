package taco;

public interface PaymentMethod {

    boolean pay(double amount);

    String getName();
}
