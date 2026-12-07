package taco;

public class AddToppingCommand implements Command {

    private final Order order;
    private final ToppingType type;
    private Taco previousTaco;

    public AddToppingCommand(Order order, ToppingType type) {
        this.order = order;
        this.type = type;
    }

    @Override
    public boolean execute() {
        if (order.getTaco() == null || order.hasTopping(type)) {
            return false;
        }
        boolean salsaClash = type == ToppingType.SALSA && order.hasTopping(ToppingType.JALAPENOS);
        boolean jalapenoClash = type == ToppingType.JALAPENOS && order.hasTopping(ToppingType.SALSA);
        if (salsaClash || jalapenoClash) {
            return false;
        }
        previousTaco = order.getTaco();
        TacoFactory factory = new TacoFactory();
        order.setTaco(factory.addTopping(previousTaco, type));
        return true;
    }

    @Override
    public void undo() {
        if (previousTaco != null) {
            order.setTaco(previousTaco);
        }
    }
}
