package taco;

public abstract class ToppingDecorator extends Taco {

    private final Taco wrappedTaco;

    public ToppingDecorator(Taco taco) {
        this.wrappedTaco = taco;
    }

    protected Taco getWrappedTaco() {
        return wrappedTaco;
    }

    public abstract ToppingType getType();
}
