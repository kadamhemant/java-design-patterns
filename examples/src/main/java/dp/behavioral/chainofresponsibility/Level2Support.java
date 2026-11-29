package dp.behavioral.chainofresponsibility;

/** AFTER: second line of support. Handles medium-severity tickets. */
public class Level2Support extends SupportHandler {

    @Override
    protected boolean canHandle(Ticket ticket) {
        return ticket.severity() == Severity.MEDIUM;
    }

    @Override
    protected String resolve(Ticket ticket) {
        return "Level 2 resolved: " + ticket.title();
    }
}
