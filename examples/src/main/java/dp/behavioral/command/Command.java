package dp.behavioral.command;

/** AFTER: the Command interface. A request becomes an object that can run and be reversed. */
public interface Command {

    void execute();

    void undo();
}
