package dp.behavioral.chainofresponsibility;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import org.junit.jupiter.api.Test;

class ChainOfResponsibilityTest {

    private SupportHandler chain() {
        SupportHandler first = new Level1Support();
        first.setNext(new Level2Support()).setNext(new ManagerSupport());
        return first;
    }

    @Test
    void ticketIsHandledByTheFirstCapableHandler() {
        assertTrue(chain().handle(new Ticket("t", Severity.LOW)).startsWith("Level 1"));
        assertTrue(chain().handle(new Ticket("t", Severity.MEDIUM)).startsWith("Level 2"));
        assertTrue(chain().handle(new Ticket("t", Severity.HIGH)).startsWith("Manager"));
    }

    @Test
    void unhandledTicketFallsOffTheEnd() {
        assertEquals("Nobody could handle: fire", chain().handle(new Ticket("fire", Severity.CRITICAL)));
    }

    @Test
    void chainOrderIsConfigurable() {
        SupportHandler reversed = new ManagerSupport();
        reversed.setNext(new Level1Support());
        assertTrue(reversed.handle(new Ticket("t", Severity.LOW)).startsWith("Level 1"));
        assertTrue(reversed.handle(new Ticket("t", Severity.MEDIUM)).startsWith("Nobody"));
    }

    @Test
    void lambdaChainStopsAtFirstAnswer() {
        List<String> calls = new ArrayList<>();
        List<Function<Ticket, Optional<String>>> chain = List.of(
                t -> { calls.add("a"); return Optional.empty(); },
                t -> { calls.add("b"); return Optional.of("handled by b"); },
                t -> { calls.add("c"); return Optional.of("handled by c"); });
        assertEquals("handled by b", LambdaChain.handle(chain, new Ticket("t", Severity.LOW)));
        assertEquals(List.of("a", "b"), calls, "handler c must never run");
    }

    @Test
    void defaultLambdaChainMatchesClassChain() {
        for (Severity s : Severity.values()) {
            Ticket t = new Ticket("x", s);
            assertEquals(chain().handle(t), LambdaChain.handle(LambdaChain.DEFAULT, t));
        }
    }
}
