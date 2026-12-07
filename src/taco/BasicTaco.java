package taco;


public abstract class BasicTaco extends Taco {

    private final String name;
    private final double basePrice;
    private final ShellType shell;

    public BasicTaco(String name, double basePrice, ShellType shell) {
        this.name = name;
        this.basePrice = basePrice;
        this.shell = shell;
    }

    public ShellType getShell() {
        return shell;
    }

    @Override
    public String getDescription() {
        String text = name + " on a " + shell.getLabel().toLowerCase();
        if (isVegetarian()) {
            text += " (vegetarian)";
        }
        return text;
    }

    @Override
    public double getPrice() {
        return basePrice + shell.getExtraPrice();
    }

    public abstract boolean isVegetarian();
}
