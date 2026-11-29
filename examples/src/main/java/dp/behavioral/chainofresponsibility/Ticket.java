package dp.behavioral.chainofresponsibility;

/** Domain: the request that travels along the chain. */
public record Ticket(String title, Severity severity) {
}
