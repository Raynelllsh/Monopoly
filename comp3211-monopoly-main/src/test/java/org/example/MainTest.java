package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import java.time.Duration;

/**
 * Unit tests for the Main class in the Monopoly game application.
 */
public class MainTest {

    private final InputStream originalIn = System.in;
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outputStream;

    /**
     * Set up the output stream to capture output.
     */
    @BeforeEach
    public void setUp() {
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    /**
     * Restore the original System.in and System.out after each test.
     */
    @AfterEach
    public void restoreSystemInputOutput() {
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    /**
     * Test the main method to ensure it runs without throwing exceptions.
     */
    @Test
    public void testMainMethod() {
        // Simulate user input to exit the game immediately
        String simulatedInput = "4\n"; // Assuming '4' is 'Exit game' in the start screen
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        // Run the main method with a timeout to prevent indefinite blocking
        assertTimeoutPreemptively(Duration.ofSeconds(5), () -> {
            Main.main(new String[]{});
        });

        // Capture the output
        String output = outputStream.toString();

        // Assert that the output contains expected text
        assertTrue(output.contains("Welcome to MONOPOLY!"), "The output should contain the welcome message");
        assertTrue(output.contains("1.New game  2.Load game  3.Help  4.Exit game"), "The output should contain the start screen options");
    }
}
