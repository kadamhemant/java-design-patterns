package dp.behavioral.chainofresponsibility;

/**
 * BEFORE: the problem.
 *
 * One method knows every support level and the exact rule for each. Reordering the
 * levels, adding a "Level 3" or skipping one for VIP customers means rewriting this
 * method. The sender is coupled to the whole escalation policy.
 */
public class BeforeSupport {

    public String handle(Ticket ticket) {
        if (ticket.severity() == Severity.LOW) {
            return "Level 1 resolved: " + ticket.title();
        } else if (ticket.severity() == Severity.MEDIUM) {
            return "Level 2 resolved: " + ticket.title();
        } else if (ticket.severity() == Severity.HIGH) {
            return "Manager resolved: " + ticket.title();
        } else {
            return "Nobody could handle: " + ticket.title();
        }
    }
}
