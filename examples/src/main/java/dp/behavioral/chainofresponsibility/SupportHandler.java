package dp.behavioral.chainofresponsibility;

/**
 * AFTER: the Handler.
 *
 * Each handler decides whether it can deal with the ticket. If not it passes the ticket
 * to the next handler. The sender only knows the first link of the chain.
 */
public abstract class SupportHandler {

    private SupportHandler next;

    /** Links the next handler and returns it, so the chain can be built fluently. */
    public SupportHandler setNext(SupportHandler next) {
        this.next = next;
        return next;
    }

    public final String handle(Ticket ticket) {
        if (canHandle(ticket)) {
            return resolve(ticket);
        }
        if (next != null) {
            return next.handle(ticket);
        }
        return "Nobody could handle: " + ticket.title();      // fell off the end of the chain
    }

    protected abstract boolean canHandle(Ticket ticket);

    protected abstract String resolve(Ticket ticket);
}
