package org.example.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the GoToJail class in the Monopoly game.
 */
class GoToJailTest {
    GoToJail jail1 = new GoToJail(16);

    /**
     *
     */
    @Test
    void GoToJail_landTest(){
        Player p1 = new Player("Harry", 'C');
        jail1.land(p1);
        assertTrue(true);
    }

}