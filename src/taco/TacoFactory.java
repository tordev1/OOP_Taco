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
}