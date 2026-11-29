package dp.behavioral.chainofresponsibility;

/** AFTER: the last link. Handles high severity; CRITICAL tickets are not handled by anyone. */
public class ManagerSupport extends SupportHandler {

    @Override
    protected boolean canHandle(Ticket ticket) {
        return ticket.severity() == Severity.HIGH;
    }

    @Override
    protected String resolve(Ticket ticket) {
        return "Manager resolved: " + ticket.title();
    }
}
