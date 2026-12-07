package taco;

public class AlPastorTaco extends BasicTaco {

    public AlPastorTaco(ShellType shell) {
        super("Al pastor taco", 30000, shell);
    }

    @Override
    public boolean isVegetarian() {
        return false;
    }
}
