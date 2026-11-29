package dp.structural.facade;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FacadeTest {

    Amplifier amp;
    Projector projector;
    StreamingPlayer player;
    Lights lights;
    HomeTheaterFacade theater;

    @BeforeEach
    void setUp() {
        amp = new Amplifier();
        projector = new Projector();
        player = new StreamingPlayer();
        lights = new Lights();
        theater = new HomeTheaterFacade(amp, projector, player, lights);
    }

    @Test
    void oneFacadeCallConfiguresAllSubsystems() {
        theater.watchMovie("Inception");
        assertTrue(amp.isOn());
        assertEquals(7, amp.volume());
        assertTrue(projector.isOn());
        assertEquals(10, lights.level());
        assertEquals("Inception", player.nowPlaying());
    }

    @Test
    void endMovieShutsEverythingDownAgain() {
        theater.watchMovie("Inception");
        theater.endMovie();
        assertFalse(amp.isOn());
        assertFalse(projector.isOn());
        assertEquals(100, lights.level());
        assertNull(player.nowPlaying());
    }

    @Test
    void subsystemsStayUsableDirectly() {
        amp.setVolume(3); // bypassing the facade is allowed
        assertEquals(3, amp.volume());
    }

    @Test
    void sessionClosesTheTheaterEvenOnException() {
        assertThrows(IllegalStateException.class, () -> {
            try (TheaterSession s = new TheaterSession(theater, "Alien")) {
                assertTrue(projector.isOn());
                throw new IllegalStateException("power cut");
            }
        });
        assertFalse(projector.isOn());
        assertEquals(100, lights.level());
    }
}
