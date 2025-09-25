package org.example.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
/**
 * Unit tests for the Chance class in the Monopoly game.
 */
public class ChanceTest {
    private Player p1;
    private Player p2;
    private Player p3;
    private Chance c1;
    private Chance c2;

    /**
     * Initializes all the players and Chance objects.
     */
    @BeforeEach
    public void setUp() {
        p1 = new Player("Sid", 'A');
        p2 = new Player("Shree", 'B');
        p3 = new Player("Alex", 'C');
        c1 = new Chance(9); // Chance tile number 9
        c2 = new Chance(15); // Chance tile number 15
    }

    /**
     * Tests the scenario where a player lands on the Chance square.
     * Verifies that the player's money is a multiple of 10 after landing on Chance.
     */
    @Test
    public void landOnChanceTest() {
        // Act
        c1.land(p1);
        c2.land(p2);

        // Assert: Check if the players' money is a multiple of 10
        assertEquals(0, p1.getMoney() % 10, "Player 1's money should be a multiple of 10 after landing on Chance.");
        assertEquals(0, p2.getMoney() % 10, "Player 2's money should be a multiple of 10 after landing on Chance.");
    }

    /**
     * Tests the scenario where multiple players land on different Chance squares.
     * Verifies that players' money changes after landing on a Chance square.
     */
    @Test
    public void multiplePlayersLandOnChanceTest() {
        // Act
        int initialMoneyP1 = p1.getMoney();
        int initialMoneyP2 = p2.getMoney();
        int initialMoneyP3 = p3.getMoney();

        c1.land(p1);
        c2.land(p2);
        c1.land(p3);

        // Assert: Check if players' money has changed after landing on Chance
        assertNotEquals(initialMoneyP1, p1.getMoney(), "Player 1's money should change after landing on Chance.");
        assertNotEquals(initialMoneyP2, p2.getMoney(), "Player 2's money should change after landing on Chance.");
        assertNotEquals(initialMoneyP3, p3.getMoney(), "Player 3's money should change after landing on Chance.");
    }
}
