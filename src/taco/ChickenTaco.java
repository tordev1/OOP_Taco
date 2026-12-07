package taco;

public class ChickenTaco extends BasicTaco {

    public ChickenTaco(ShellType shell) {
        super("Chicken taco", 25000, shell);
    }

    @Override
    public boolean isVegetarian() {
        return false;
    }
}
