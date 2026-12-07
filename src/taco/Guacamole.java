package taco;

public class Guacamole extends ToppingDecorator {

    private static final double PRICE = 6000;

    public Guacamole(Taco taco) {
        super(taco);
    }

    @Override
    public String getDescription() {
        return getWrappedTaco().getDescription() + ", guacamole";
    }

    @Override
    public double getPrice() {
        return getWrappedTaco().getPrice() + PRICE;
    }

    @Override
    public ToppingType getType() {
        return ToppingType.GUACAMOLE;
    }
}
