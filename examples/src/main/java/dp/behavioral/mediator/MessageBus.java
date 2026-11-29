package dp.behavioral.mediator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Modern Java twist: an event-bus style mediator. Components publish records to a topic
 * and subscribe with lambdas; none of them knows who else is listening. This is the
 * idea behind Spring's {@code ApplicationEventPublisher} and Guava's EventBus.
 */
public class MessageBus {

    public record Message(String topic, String sender, String body) {}

    private final Map<String, List<Consumer<Message>>> subscribers = new HashMap<>();

    public void subscribe(String topic, Consumer<Message> handler) {
        subscribers.computeIfAbsent(topic, t -> new ArrayList<>()).add(handler);
    }

    public void publish(String topic, String sender, String body) {
        Message message = new Message(topic, sender, body);
        subscribers.getOrDefault(topic, List.of()).forEach(handler -> handler.accept(message));
    }
}
