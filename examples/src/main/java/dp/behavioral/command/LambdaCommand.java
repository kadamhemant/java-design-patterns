package dp.behavioral.command;

/**
 * Modern Java twist: a command is just "do this" plus "undo that", so two lambdas are
 * enough. No new class per action. A command that never needs undo is simply a
 * {@link Runnable}, which is how {@code ExecutorService.submit} and Swing actions work.
 */
public record LambdaCommand(Runnable action, Runnable inverse) implements Command {

    @Override
    public void execute() {
        action.run();
    }

    @Override
    public void undo() {
        inverse.run();
    }
}
