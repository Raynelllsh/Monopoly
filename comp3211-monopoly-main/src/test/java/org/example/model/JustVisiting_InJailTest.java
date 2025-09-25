package org.example.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 *
 */
class JustVisiting_InJailTest {
    private Property central;
    private Player p1;
    private Player p2;
    private JustVisiting_InJail js;

    /**
     *
     */
    @BeforeEach
    void setUp() {
        central = new Property("Central", 800, 90, 2); // Property with price 800 and rent 90
        p1 = new Player("Patrick", 'A'); // Initial money assumed to be 1500
        p2 = new Player("Lizy", 'B'); // Initial money assumed to be 1500
        js = new JustVisiting_InJail(5);
    }

    /**
     *
     */
    @Test
    void land() {
        js.land(p1);
        assertEquals(0, p1.getJailTime());
        p1.setInJail(true);
        js.land(p1);
        assertEquals(3, p1.getJailTime());
    }
}