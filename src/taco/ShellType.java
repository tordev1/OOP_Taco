package taco;

public enum ShellType {
    SOFT_CORN("Soft corn tortilla", 0),
    HARD_SHELL("Crispy hard shell", 2000),
    FLOUR("Flour tortilla", 1000);

    private final String label;
    private final double extraPrice;

    ShellType(String label, double extraPrice) {
        this.label = label;
        this.extraPrice = extraPrice;
    }

    public String getLabel() {
        return label;
    }

    public double getExtraPrice() {
        return extraPrice;
    }
}
