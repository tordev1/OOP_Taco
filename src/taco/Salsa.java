package taco;

public class Salsa extends ToppingDecorator {

    private static final double PRICE = 2000;

    public Salsa(Taco taco) {
        super(taco);
    }

    @Override
    public String getDescription() {
        return getWrappedTaco().getDescription() + ", salsa";
    }

    @Override
    public double getPrice() {
        return getWrappedTaco().getPrice() + PRICE;
    }

    @Override
    public ToppingType getType() {
        return ToppingType.SALSA;
    }
}
