package taco;

public class SourCream extends ToppingDecorator {

    private static final double PRICE = 2500;

    public SourCream(Taco taco) {
        super(taco);
    }

    @Override
    public String getDescription() {
        return getWrappedTaco().getDescription() + ", sour cream";
    }

    @Override
    public double getPrice() {
        return getWrappedTaco().getPrice() + PRICE;
    }

    @Override
    public ToppingType getType() {
        return ToppingType.SOUR_CREAM;
    }
}
