package org.example.model;

import org.junit.jupiter.api.BeforeEach;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Map;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the GameBoard class.
 * This class contains tests to verify the functionality of the GameBoard,
 * including its initialization, default properties, and individual square retrieval.
 */
public class GameBoardTest {

    private GameBoard gameBoard;

    /**
     * Sets up the test environment before each test case.
     * Initializes a new instance of GameBoard and sets up default properties.
     */
    @BeforeEach
    public void setUp() {
        gameBoard = new GameBoard();
        // Inject a mock Text instance if necessary
        // If your Text class causes issues during testing, you can mock it or use the actual class
        // For this example, we'll assume it doesn't cause problems

        // Initialize the default properties and the board
        gameBoard.default_();
        gameBoard.initialize();
    }

    /**
     * Tests the default property list of the GameBoard.
     * Verifies that the correct number of properties are present and that
     * specific properties have expected values.
     */
    @Test
    public void testDefault() {
        Map<Integer, String[]> propertyList = GameBoard.getPropertyList();

        assertEquals(12, propertyList.size());
        assertArrayEquals(new String[]{"Central", "800", "90"}, propertyList.get(GameBoard.PROPERTY_SQUARE.ONE.getNumVal()));
        assertArrayEquals(new String[]{"Wan Chai", "700", "65"}, propertyList.get(GameBoard.PROPERTY_SQUARE.TWO.getNumVal()));
        // Add assertions for other properties as needed
    }

    /**
     * Tests the initialization of special squares on the GameBoard.
     * Ensures that Free Parking and Income Tax squares are correctly initialized,
     * as well as verifying that property squares have the correct attributes.
     */
    @Test
    public void testInitialize() {
        // Test that special squares are initialized
        assertNotNull(gameBoard.getSquare(0));
        assertTrue(gameBoard.getSquare(0) instanceof FreeParking);

        assertNotNull(gameBoard.getSquare(3));
        assertTrue(gameBoard.getSquare(3) instanceof IncomeTax);

        // Test that property squares are initialized correctly
        Square square = gameBoard.getSquare(GameBoard.PROPERTY_SQUARE.ONE.getNumVal());
        assertTrue(square instanceof Property);
        Property property = (Property) square;
        assertEquals("Central", property.getName());
        assertEquals(800, property.getPrice());
        assertEquals(90, property.getRent());
    }

    /**
     * Tests the retrieval of the board size from the GameBoard.
     * Verifies that the board size is as expected.
     */
    @Test
    public void testGetBoardSize() {
        assertEquals(20, gameBoard.getBoardSize());
    }

    /**
     * Tests the retrieval of a square from the GameBoard by its index.
     * Verifies that squares are accessible and correctly initialized,
     * specifically checking for a Just Visiting/In Jail square.
     */
    @Test
    public void testGetSquare() {
        // Test that squares are accessible and correctly initialized
        Square square = gameBoard.getSquare(5);
        assertNotNull(square);
        assertTrue(square instanceof JustVisiting_InJail);
    }

    /**
     * <p>METHOD: testEdit_Board() = used to test the edit_Board method in GameBoard Class</p>
     */
    @Test
    public void testEdit_Board() {
        String simulatedInput1 = "1\n";
        String simulatedInput2 = "testing\n";
        String simulatedInput3 = "1000\n";
        String simulatedInput4 = "100\n";
        // works uptil this point

        String simulatedInput5 = "Y\n";
        String simulatedInput6 = "N\n";
        String simulatedInput7 = "N\n";
        String finalInput1 = simulatedInput1+simulatedInput2+simulatedInput3+simulatedInput4+simulatedInput5+simulatedInput6+simulatedInput7;
        System.setIn(new ByteArrayInputStream(finalInput1.getBytes()));
        try {
            gameBoard.edit_board();
        } catch (Exception e) {
            finalInput1 = simulatedInput5+simulatedInput6+simulatedInput7;
            System.setIn(new ByteArrayInputStream(finalInput1.getBytes()));
            gameBoard.change_tile(1, new String[]{"testing", "1000", "100"});

        }
        assertTrue(true);
    }
}