package org.example.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for the FreeParking class.
 */
public class FreeParkingTest {
    private FreeParking freeParking;
    private Player player;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

    /**
     * Sets up the test environment by initializing the FreeParking and Player instances.
     * Redirects the standard output to capture print statements for verification.
     */
    @BeforeEach
    public void setUp() {
        freeParking = new FreeParking(20);
        player = new Player("Test Player", 'A'); // Creating a real player instance
        System.setOut(new PrintStream(outputStream));
    }

    /**
     * Tests the land method of the FreeParking class to ensure that the correct message is printed
     * when a player lands on the Free Parking square.
     * The output should contain the string "Free Parking".
     */
    @Test
    public void testLandOnFreeParking() {
        // Call the land method with the player
        freeParking.land(player);
        String output = outputStream.toString();
        assertTrue(output.contains("Free Parking"), "The output should contain Free Parking");
    }
}