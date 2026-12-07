package taco;

public interface Command {

    boolean execute();

    void undo();
}
