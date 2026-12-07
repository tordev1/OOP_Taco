package taco;

public class CashPayment implements PaymentMethod {

    private final double cashGiven;

    public CashPayment(double cashGiven) {
        this.cashGiven = cashGiven;
    }

    @Override
    public boolean pay(double amount) {
        if (cashGiven < amount) {
            System.out.println("Sorry, " + String.format("%,.0f UZS", cashGiven)
                    + " is not enough. The total is " + String.format("%,.0f UZS", amount) + ".");
            return false;
        }
        System.out.println("Payment received. Your change is "
                + String.format("%,.0f UZS", cashGiven - amount) + ".");
        return true;
    }

    @Override
    public String getName() {
        return "Cash";
    }
}
