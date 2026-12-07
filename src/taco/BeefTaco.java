package taco;

public class BeefTaco extends BasicTaco {

    public BeefTaco(ShellType shell) {
        super("Beef taco", 28000, shell);
    }

    @Override
    public boolean isVegetarian() {
        return false;
    }
}
