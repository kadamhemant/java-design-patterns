package dp.behavioral.mediator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class MediatorTest {

    @Test
    void broadcastReachesEveryoneExceptTheSender() {
        ChatRoom room = new ChatRoom();
        User ann = new User("Ann", room);
        User bob = new User("Bob", room);
        User cy = new User("Cy", room);

        ann.say("hi");

        assertEquals(List.of("Ann: hi"), bob.inbox());
        assertEquals(List.of("Ann: hi"), cy.inbox());
        assertTrue(ann.inbox().isEmpty());
    }

    @Test
    void whisperReachesOnlyTheTarget() {
        ChatRoom room = new ChatRoom();
        User ann = new User("Ann", room);
        User bob = new User("Bob", room);
        User cy = new User("Cy", room);

        ann.whisper("Bob", "secret");

        assertEquals(List.of("Ann (private): secret"), bob.inbox());
        assertTrue(cy.inbox().isEmpty());
    }

    @Test
    void mediatorEnforcesRulesCentrally() {
        ChatRoom room = new ChatRoom();
        User ann = new User("Ann", room);
        User bob = new User("Bob", room);
        room.mute("Ann");
        ann.say("ignored");
        assertTrue(bob.inbox().isEmpty());
    }

    @Test
    void messageBusDeliversToAllSubscribersOfATopic() {
        MessageBus bus = new MessageBus();
        List<MessageBus.Message> a = new ArrayList<>();
        List<MessageBus.Message> b = new ArrayList<>();
        bus.subscribe("t", a::add);
        bus.subscribe("t", b::add);
        bus.subscribe("other", m -> { throw new AssertionError("wrong topic"); });

        bus.publish("t", "me", "body");

        assertEquals(new MessageBus.Message("t", "me", "body"), a.get(0));
        assertEquals(1, b.size());
    }
}
