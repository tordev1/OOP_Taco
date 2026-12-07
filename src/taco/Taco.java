package taco;


public abstract class Taco {

    public abstract String getDescription();

    public abstract double getPrice();

    @Override
    public String toString() {
        return getDescription() + " | Price: " + String.format("%,.0f UZS", getPrice());
    }
}
