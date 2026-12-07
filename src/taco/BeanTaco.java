package taco;

public class BeanTaco extends BasicTaco {

    public BeanTaco(ShellType shell) {
        super("Bean taco", 20000, shell);
    }

    @Override
    public boolean isVegetarian() {
        return true;
    }
}
