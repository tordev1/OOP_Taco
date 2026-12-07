package taco;

public class TacoFactory {

    public Taco createTaco(TacoType type, ShellType shell) {
        switch (type) {
            case BEEF:
                return new BeefTaco(shell);
            case CHICKEN:
                return new ChickenTaco(shell);
            case AL_PASTOR:
                return new AlPastorTaco(shell);
            case BEAN:
                return new BeanTaco(shell);
            default:
                throw new IllegalArgumentException("Unknown taco type: " + type);
        }
    }

    public Taco addTopping(Taco taco, ToppingType type) {
        switch (type) {
            case CHEESE:
                return new Cheese(taco);
            case GUACAMOLE:
                return new Guacamole(taco);
            case SALSA:
                return new Salsa(taco);
            case SOUR_CREAM:
                return new SourCream(taco);
            case JALAPENOS:
                return new Jalapenos(taco);
            default:
                throw new IllegalArgumentException("Unknown topping type: " + type);
        }
    }
}