package taco;

public class Jalapenos extends ToppingDecorator {

    private static final double PRICE = 1500;

    public Jalapenos(Taco taco) {
        super(taco);
    }

    @Override
    public String getDescription() {
        return getWrappedTaco().getDescription() + ", jalapenos";
    }

    @Override
    public double getPrice() {
        return getWrappedTaco().getPrice() + PRICE;
    }

    @Override
    public ToppingType getType() {
        return ToppingType.JALAPENOS;
    }
}
