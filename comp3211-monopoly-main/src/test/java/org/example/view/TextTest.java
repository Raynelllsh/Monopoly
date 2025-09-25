package org.example.view;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Text class in the Monopoly game.
 */
public class TextTest {

    private Text text;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

    /**
     * Set up the Text instance and redirect output stream for testing.
     */
    @BeforeEach
    public void setUp() {
        text = new Text();
        System.setOut(new PrintStream(outputStream));
    }

    /**
     * Test the printCentered method to verify that the output contains the given text.
     */
    @Test
    public void testPrintCentered() {
        String testText = "Welcome to MONOPOLY!";
        Text.printCentered(testText);
        String output = outputStream.toString();
        assertTrue(output.contains(testText), "The output should contain the centered text");
    }

    /**
     * Test the logoScreen method to verify that the logo is printed correctly.
     */
    @Test
    public void testLogoScreen() {
        text.logoScreen();
        String output = outputStream.toString();
        assertTrue(output.contains("............::;+++;:........::+X:.:$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$&X::::+Xx:.........:x$$$;::::x$$$$$$$$$$$$$$$$$$$$$$$$$$$$$x:............................."), "The output should contain part of the logo");
    }

    /**
     * Test the startScreen method to verify that the start screen is printed correctly.
     */
    @Test
    public void testStartScreen() {
        text.startScreen();
        String output = outputStream.toString();
        assertTrue(output.contains("Welcome to MONOPOLY!"), "The output should contain the welcome message");
        assertTrue(output.contains("1.New game  2.Load game  3.Help  4.Exit game"), "The output should contain the start screen options");
    }

    /**
     * Test the helpScreen method to verify that the help screen is printed correctly.
     */
    @Test
    public void testHelpScreen() {
        text.helpScreen();
        String output = outputStream.toString();
        assertTrue(output.contains("================================ HELP SCREEN ================================="), "The output should contain the help screen header");
        assertTrue(output.contains("Monopoly is a classic board game"), "The output should contain the help screen introduction");
        assertTrue(output.contains("The goal of the game is to become the richest player"), "The output should contain the goal of the game");
        assertTrue(output.contains("---------------------------------Basic Rules----------------------------------"));
        assertTrue(output.contains("---------------------------Types of Board Spaces------------------------------"));
        assertTrue(output.contains("4. A round is complete when each player has had one turn."));
    }
}



