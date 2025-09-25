package org.example.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * A simple implementation of Square for testing purposes.
 */
class TestSquare extends Square {
    public TestSquare(int tileNumber) {
        super(tileNumber);
    }

    @Override
    public void land(Player player) {
        // Simple implementation for testing purposes
        player.setPosition(getTileNumber());
    }
}

public class SquareTest {

    /**
     * Tests the constructor and the getTileNumber method.
     */
    @Test
    public void testGetTileNumber() {
        int tileNumber = 5;
        Square square = new TestSquare(tileNumber);
        assertEquals(tileNumber, square.getTileNumber(), "Tile number should match the provided value.");
    }

    /**
     * Tests the land method to ensure it correctly interacts with the Player.
     */
    @Test
    public void testLand() {
        int tileNumber = 8;
        Square square = new TestSquare(tileNumber);
        Player player = new Player("John", 'A');

        square.land(player);

        assertEquals(tileNumber, player.getPosition(), "Player position should be updated to the tile number after landing.");
    }
}