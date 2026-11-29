package dp.behavioral.chainofresponsibility;

/** AFTER: first line of support. Handles only low-severity tickets. */
public class Level1Support extends SupportHandler {

    @Override
    protected boolean canHandle(Ticket ticket) {
        return ticket.severity() == Severity.LOW;
    }

    @Override
    protected String resolve(Ticket ticket) {
        return "Level 1 resolved: " + ticket.title();
    }
}
