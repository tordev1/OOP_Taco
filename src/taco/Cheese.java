package taco;

public class Cheese extends ToppingDecorator {

    private static final double PRICE = 3000;

    public Cheese(Taco taco) {
        super(taco);
    }

    @Override
    public String getDescription() {
        return getWrappedTaco().getDescription() + ", cheese";
    }

    @Override
    public double getPrice() {
        return getWrappedTaco().getPrice() + PRICE;
    }

    @Override
    public ToppingType getType() {
        return ToppingType.CHEESE;
    }
}
