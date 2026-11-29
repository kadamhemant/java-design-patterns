package dp.behavioral.chainofresponsibility;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

/**
 * Modern Java twist: a handler is just a function that either answers or returns empty.
 * A chain is a list of such functions, and a lazy stream stops at the first answer, so
 * later handlers never run. This is the shape of servlet filters and logging handlers.
 */
public final class LambdaChain {

    private LambdaChain() {}

    public static final List<Function<Ticket, Optional<String>>> DEFAULT = List.of(
            t -> t.severity() == Severity.LOW ? Optional.of("Level 1 resolved: " + t.title()) : Optional.empty(),
            t -> t.severity() == Severity.MEDIUM ? Optional.of("Level 2 resolved: " + t.title()) : Optional.empty(),
            t -> t.severity() == Severity.HIGH ? Optional.of("Manager resolved: " + t.title()) : Optional.empty());

    public static String handle(List<Function<Ticket, Optional<String>>> chain, Ticket ticket) {
        return chain.stream()
                .map(handler -> handler.apply(ticket))
                .flatMap(Optional::stream)
                .findFirst()
                .orElse("Nobody could handle: " + ticket.title());
    }
}
