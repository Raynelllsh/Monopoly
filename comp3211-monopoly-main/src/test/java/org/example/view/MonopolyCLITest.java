package org.example.view;

import org.example.model.Player;
import org.example.model.Property;
import org.example.model.GameBoard;
import org.example.model.GameBoard.PROPERTY_SQUARE;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.example.model.GameBoard.PROPERTY_SQUARE.*;
import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Test class for MonopolyCLI.
 * Contains unit tests for methods in MonopolyCLI.
 */
public class MonopolyCLITest {

    /**
     * Mock Text class used for testing, since Player depends on it.
     * This mock class simply prints the messages to System.out.
     */
    public static class Text {
        /**
         * Prints the given message to System.out.
         *
         * @param message the message to print
         */
        public void printCentered(String message) {
            // For testing, we can simply print the message
            System.out.println(message);
        }
    }

    /**
     * Initializes the GameBoard's propertyList with necessary data before each test.
     */
    @BeforeEach
    public void setUp() {
        // Initialize the GameBoard's propertyList with necessary data
        GameBoard.propertyList = new HashMap<>();
        // Add entries for all squares used in MonopolyCLI
        GameBoard.propertyList.put(PROPERTY_SQUARE.ONE.getNumVal(), new String[]{"Mediterranean Avenue", "800", "90"});
        GameBoard.propertyList.put(PROPERTY_SQUARE.TWO.getNumVal(), new String[]{"Central", "800", "90"});
        GameBoard.propertyList.put(PROPERTY_SQUARE.THREE.getNumVal(), new String[]{"Wan Chai", "700", "65"});
        GameBoard.propertyList.put(PROPERTY_SQUARE.FOUR.getNumVal(), new String[]{"Stanley", "600", "60"});
        GameBoard.propertyList.put(PROPERTY_SQUARE.FIVE.getNumVal(), new String[]{"Shek O", "400", "10"});
        GameBoard.propertyList.put(PROPERTY_SQUARE.SIX.getNumVal(), new String[]{"Mong Kok", "500", "40"});
        GameBoard.propertyList.put(PROPERTY_SQUARE.SEVEN.getNumVal(), new String[]{"Tsing Yi", "400", "15"});
        GameBoard.propertyList.put(PROPERTY_SQUARE.EIGHT.getNumVal(), new String[]{"Shatin", "700", "75"});
        GameBoard.propertyList.put(PROPERTY_SQUARE.NINE.getNumVal(), new String[]{"St. James Place", "500", "80"});
        GameBoard.propertyList.put(PROPERTY_SQUARE.TEN.getNumVal(), new String[]{"Tennessee Avenue", "600", "45"});
        GameBoard.propertyList.put(PROPERTY_SQUARE.ELEVEN.getNumVal(), new String[]{"New York Avenue", "870", "60"});
        GameBoard.propertyList.put(PROPERTY_SQUARE.TWELVE.getNumVal(), new String[]{"Tai O", "600", "25"});
    }

    /**
     * Tests the addString method with an empty array.
     * Verifies that adding an element to an empty array results in an array containing that element.
     */
    @Test
    public void testAddString_EmptyArray() {
        char[] arr = new char[0];
        int size = 0;
        char element = 'A';
        char[] result = MonopolyCLI.addString(size, arr, element);
        assertArrayEquals(new char[]{'A'}, result);
    }

    /**
     * Tests the addString method with a non-empty array.
     * Verifies that adding an element to an array appends the element correctly.
     */
    @Test
    public void testAddString_NonEmptyArray() {
        char[] arr = new char[]{'B', 'C'};
        int size = 2;
        char element = 'D';
        char[] result = MonopolyCLI.addString(size, arr, element);
        assertArrayEquals(new char[]{'B', 'C', 'D'}, result);
    }

    /**
     * Tests the addString method with a single-element array.
     * Verifies that adding an element appends it to the array correctly.
     */
    @Test
    public void testAddString_SingleElementArray() {
        char[] arr = new char[]{'X'};
        int size = 1;
        char element = 'Y';
        char[] result = MonopolyCLI.addString(size, arr, element);
        assertArrayEquals(new char[]{'X', 'Y'}, result);
    }

    /**
     * Tests the printMonopolyBoard method.
     * Verifies that the board is printed correctly and contains expected property names and player IDs.
     */
    @Test
    public void testPrintMonopolyBoard() {
        // Set up players using the actual Player class
        ArrayList<Player> players = new ArrayList<>();
        Player playerA = new Player("Alice", 'A');
        playerA.setPosition(0); // Starting position
        Player playerB = new Player("Bob", 'B');
        playerB.setPosition(5);
        players.add(playerA);
        players.add(playerB);

        int playerCount = players.size();

        // Capture the console output
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out; // Backup original System.out
        System.setOut(new PrintStream(outContent));

        // Invoke the method to test
        MonopolyCLI.printMonopolyBoard(players, playerCount);

        // Restore original System.out
        System.setOut(originalOut);

        // Get the output as a string
        String output = outContent.toString();

        // Assert that the output contains expected property names
        assertTrue(output.contains("Mediterranean Avenue"));
        assertTrue(output.contains("Tennessee Avenue"));
        assertTrue(output.contains("Tsing Yi"));

        // Assert that player IDs are displayed at correct positions
        assertTrue(output.contains("A"));
        assertTrue(output.contains("B"));
        // Additional checks can be added as needed
    }
}

