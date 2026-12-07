package taco;

import java.util.Scanner;


public class OrderApp {

    private final Scanner scanner = new Scanner(System.in);
    private final Order order = new Order();

    public void start() {
        order.addObserver(new ConsoleNotifier());
        System.out.println("=== Welcome to Taco Time! ===");

        chooseTaco();
        chooseToppings();

        boolean finished = false;
        while (!finished) {
            System.out.println();
            System.out.println("Your total is " + String.format("%,.0f UZS", order.getTotal()) + ".");
            System.out.println("1. Place the order");
            System.out.println("2. Cancel the order");
            int choice = readChoice(1, 2);
            if (choice == 1) {
                PaymentMethod payment = choosePayment();
                if (order.checkout(payment)) {
                    finished = true;
                } else {
                    System.out.println("Please try again or choose another payment method.");
                }
            } else {
                order.cancel();
                finished = true;
            }
        }
        System.out.println("Thank you for visiting Taco Time. Goodbye!");
    }

    private void chooseTaco() {
        TacoFactory factory = new TacoFactory();

        System.out.println();
        System.out.println("Please choose your taco:");
        TacoType[] types = TacoType.values();
        for (int i = 0; i < types.length; i++) {
            Taco sample = factory.createTaco(types[i], ShellType.SOFT_CORN);
            System.out.println((i + 1) + ". " + formatName(types[i].name())
                    + " - " + String.format("%,.0f UZS", sample.getPrice()));
        }
        TacoType type = types[readChoice(1, types.length) - 1];

        System.out.println();
        System.out.println("Please choose your shell (only one shell per taco):");
        ShellType[] shells = ShellType.values();
        for (int i = 0; i < shells.length; i++) {
            String extra = shells[i].getExtraPrice() > 0
                    ? "+" + String.format("%,.0f UZS", shells[i].getExtraPrice())
                    : "no extra charge";
            System.out.println((i + 1) + ". " + shells[i].getLabel() + " (" + extra + ")");
        }
        ShellType shell = shells[readChoice(1, shells.length) - 1];

        order.setTaco(factory.createTaco(type, shell));
    }

    private void chooseToppings() {
        TacoFactory factory = new TacoFactory();
        ToppingType[] toppings = ToppingType.values();
        int undoOption = toppings.length + 1;
        int finishOption = toppings.length + 2;

        boolean done = false;
        while (!done) {
            System.out.println();
            System.out.println("Would you like to add a topping?");
            for (int i = 0; i < toppings.length; i++) {
                double toppingPrice = factory.addTopping(order.getTaco(), toppings[i]).getPrice()
                        - order.getTaco().getPrice();
                System.out.println((i + 1) + ". " + formatName(toppings[i].name())
                        + " (+" + String.format("%,.0f UZS", toppingPrice) + ")");
            }
            System.out.println(undoOption + ". Undo the last topping");
            System.out.println(finishOption + ". Finish customising");

            int choice = readChoice(1, finishOption);
            if (choice <= toppings.length) {
                order.executeCommand(new AddToppingCommand(order, toppings[choice - 1]));
            } else if (choice == undoOption) {
                if (!order.undoLast()) {
                    System.out.println("There is nothing to undo yet.");
                }
            } else {
                done = true;
            }
        }
    }

    private PaymentMethod choosePayment() {
        System.out.println();
        System.out.println("How would you like to pay?");
        System.out.println("1. Cash");
        System.out.println("2. Card");
        int choice = readChoice(1, 2);

        if (choice == 1) {
            double cash = -1;
            while (cash <= 0) {
                System.out.print("Please enter the amount of cash (UZS): ");
                String line = readLine().trim();
                try {
                    cash = Double.parseDouble(line);
                    if (Double.isNaN(cash) || Double.isInfinite(cash) || cash <= 0) {
                        cash = -1;
                        System.out.println("Please enter a positive amount, for example 50000.");
                    }
                } catch (NumberFormatException e) {
                    cash = -1;
                    System.out.println("Please enter a number, for example 50000.");
                }
            }
            return new CashPayment(cash);
        }

        System.out.print("Please enter your 16-digit card number: ");
        String cardNumber = readLine().replace(" ", "");
        return new CardPayment(cardNumber);
    }

    private int readChoice(int min, int max) {
        while (true) {
            System.out.print("Enter your choice (" + min + "-" + max + "): ");
            String line = readLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // not a number: fall through to the message below
            }
            System.out.println("Sorry, that is not a valid option. Please try again.");
        }
    }

    private String readLine() {
        if (!scanner.hasNextLine()) {
            System.out.println();
            System.out.println("No more input was received. Goodbye!");
            System.exit(0);
        }
        return scanner.nextLine();
    }

    private String formatName(String name) {
        String text = name.replace('_', ' ').toLowerCase();
        return Character.toUpperCase(text.charAt(0)) + text.substring(1);
    }
}
