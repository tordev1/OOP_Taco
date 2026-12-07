package taco;

public class CardPayment implements PaymentMethod {

    private final String cardNumber;

    public CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(double amount) {
        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            System.out.println("Sorry, the card number must contain exactly 16 digits.");
            return false;
        }
        String lastDigits = cardNumber.substring(12);
        System.out.println("The card ending in " + lastDigits + " has been charged "
                + String.format("%,.0f UZS", amount) + ".");
        return true;
    }

    @Override
    public String getName() {
        return "Card";
    }
}
