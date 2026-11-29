package dp.behavioral.mediator;

/**
 * Client: runs the "before" and "after" side by side and prints what happens.
 *
 * Run: {@code mvn -q compile exec:java -Dexec.mainClass=dp.behavioral.mediator.Demo}
 */
public class Demo {

    public static void main(String[] args) {
        System.out.println("=== BEFORE: every user linked to every other user ===");
        BeforeUser a = new BeforeUser("Ann");
        BeforeUser b = new BeforeUser("Bob");
        BeforeUser c = new BeforeUser("Cy");
        a.connectTo(b); a.connectTo(c);
        b.connectTo(a); b.connectTo(c);
        c.connectTo(a); c.connectTo(b);
        System.out.println("  3 users needed 6 connections   <-- grows as n*(n-1)");
        a.send("hello all");
        System.out.println("  Bob's inbox: " + b.inbox);

        System.out.println();
        System.out.println("=== AFTER: Mediator (ChatRoom) ===");
        ChatRoom room = new ChatRoom();
        User ann = new User("Ann", room);
        User bob = new User("Bob", room);
        User cy = new User("Cy", room);
        ann.say("hello all");
        bob.whisper("Cy", "psst, lunch?");
        System.out.println("  Ann's inbox: " + ann.inbox());
        System.out.println("  Bob's inbox: " + bob.inbox());
        System.out.println("  Cy's inbox : " + cy.inbox());
        room.mute("Cy");
        cy.say("anyone there?");
        System.out.println("  after muting Cy, Bob's inbox: " + bob.inbox() + "   <-- rule lives in the mediator");

        System.out.println();
        System.out.println("=== MODERN JAVA: event bus mediator with lambdas ===");
        MessageBus bus = new MessageBus();
        bus.subscribe("orders", m -> System.out.println("  [Billing]  got " + m));
        bus.subscribe("orders", m -> System.out.println("  [Shipping] got " + m));
        bus.publish("orders", "Checkout", "order #42 placed");
    }
}
