//package org.example.controller;
//
//import org.example.model.GameBoard;
//import org.example.model.Player;
//import org.example.view.Text;
//import org.junit.jupiter.api.*;
//import static org.junit.jupiter.api.Assertions.*;
//import java.io.*;
//import java.lang.reflect.Field;
//import java.lang.reflect.Method;
//import java.util.*;
//
//public class GameTest {
//
//private Game game;
//private InputStream originalIn;
//private PrintStream originalOut;
//private ByteArrayOutputStream outContent;
//
//@BeforeEach
//public void setUp() {
//    originalIn = System.in;
//    originalOut = System.out;
//    outContent = new ByteArrayOutputStream();
//    System.setOut(new PrintStream(outContent));
//}
//
//@AfterEach
//public void tearDown() {
//    // Restore System.in and System.out
//    System.setIn(originalIn);
//    System.setOut(originalOut);
//
//    // Clean up savedData.json file if it exists
//    File file = new File("savedData.json");
//    if (file.exists()) {
//        file.delete();
//    }
//}
//
///**
// * Tests the getPlayerCount and setPlayerCount methods.
// */
////@Test
////public void testGetAndSetPlayerCount() {
////    game = new Game();
////    game.setPlayerCount(4);
////    assertEquals(4, game.getPlayerCount(), "Player count should be 4");
////}
//
///**
// * Tests the getRoundCount and setRoundCount methods.
// */
////@Test
////public void testGetAndSetRoundCount() {
////    game = new Game();
////    game.setRoundCount(5);
////    assertEquals(5, game.getRoundCount(), "Round count should be 5");
////}
//
///**
// * Tests the saveGame and loadGame methods.
// * Verifies that the game state is saved and loaded correctly.
// */
////@Test
////public void testSaveAndLoadGame() {
////    game = new Game();
////    // Prepare test data
////    ArrayList<Player> testPlayers = new ArrayList<>();
////    Player player1 = new Player("Alice", 'A');
////    player1.setMoney(1500);
////    player1.setPosition(5);
////    Player player2 = new Player("Bob", 'B');
////    player2.setMoney(1300);
////    player2.setPosition(10);
////    testPlayers.add(player1);
////    testPlayers.add(player2);
////
////    Map<Integer, String[]> testPropertyList = new HashMap<>();
////    testPropertyList.put(1, new String[]{"Mediterranean Avenue", "60", "2"});
////    testPropertyList.put(3, new String[]{"Baltic Avenue", "60", "4"});
////
////    // Set players and propertyList in Game
////    try {
////        Field playersField = Game.class.getDeclaredField("players");
////        playersField.setAccessible(true);
////        playersField.set(game, testPlayers);
////
////        // Set propertyList in GameBoard
////        GameBoard.propertyList = testPropertyList;
////
////    } catch (NoSuchFieldException | IllegalAccessException e) {
////        fail("Failed to set private fields via reflection: " + e.getMessage());
////    }
////
////    // Call saveGame
////    game.saveGame(testPlayers, GameBoard.propertyList);
////
////    // Verify output
////    String output = outContent.toString();
////    assertTrue(output.contains("Game was successfully saved"), "Save confirmation message should be printed");
////
////    // Clear game state
////    try {
////        Field playersField = Game.class.getDeclaredField("players");
////        playersField.setAccessible(true);
////        playersField.set(game, new ArrayList<>());
////
////        Field playerCountField = Game.class.getDeclaredField("playerCount");
////        playerCountField.setAccessible(true);
////        playerCountField.setInt(game, 0);
////
////        // Also clear propertyList
////        GameBoard.propertyList = new HashMap<>();
////
////    } catch (NoSuchFieldException | IllegalAccessException e) {
////        fail("Failed to clear game state via reflection: " + e.getMessage());
////    }
////
////    // Reset output stream
////    outContent.reset();
////
////    // Call loadGame
////    game.loadGame();
////
////    // Verify that data is loaded
////    try {
////        Field playersField = Game.class.getDeclaredField("players");
////        playersField.setAccessible(true);
////        ArrayList<Player> loadedPlayers = (ArrayList<Player>) playersField.get(game);
////        assertEquals(2, loadedPlayers.size(), "There should be 2 players loaded");
////        assertEquals("Alice", loadedPlayers.get(0).getName(), "First player's name should be Alice");
////        assertEquals('A', loadedPlayers.get(0).getId(), "First player's ID should be 'A'");
////        assertEquals(1500, loadedPlayers.get(0).getMoney(), "First player's money should be 1500");
////        assertEquals(5, loadedPlayers.get(0).getPosition(), "First player's position should be 5");
////
////        assertEquals("Bob", loadedPlayers.get(1).getName(), "Second player's name should be Bob");
////        assertEquals('B', loadedPlayers.get(1).getId(), "Second player's ID should be 'B'");
////        assertEquals(1300, loadedPlayers.get(1).getMoney(), "Second player's money should be 1300");
////        assertEquals(10, loadedPlayers.get(1).getPosition(), "Second player's position should be 10");
////
////        Field playerCountField = Game.class.getDeclaredField("playerCount");
////        playerCountField.setAccessible(true);
////        int playerCount = playerCountField.getInt(game);
////        assertEquals(2, playerCount, "Player count should be 2 after loading");
////
////        // Verify propertyList
////        assertEquals(2, GameBoard.propertyList.size(), "Property list should have 2 entries after loading");
////        assertArrayEquals(new String[]{"Mediterranean Avenue", "60", "2"}, GameBoard.propertyList.get(1));
////        assertArrayEquals(new String[]{"Baltic Avenue", "60", "4"}, GameBoard.propertyList.get(3));
////
////    } catch (NoSuchFieldException | IllegalAccessException e) {
////        fail("Failed to access game state via reflection: " + e.getMessage());
////    }
////}
//
///**
// * Tests the newGame method by simulating user input.
// * Verifies that the players are initialized correctly.
// */
////@Test
////public void testNewGame() {
////    // Simulate user input
////    String simulatedInput = "2\nAlice\nBob\n1\n";
////    System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));
////
////    // Instantiate Game after redirecting System.in
////    game = new Game();
////
////    // Since the newGame method is private, we use reflection to access it
////    try {
////        Method newGameMethod = Game.class.getDeclaredMethod("newGame");
////        newGameMethod.setAccessible(true);
////        newGameMethod.invoke(game);
////
////        // After invoking newGame, check the state of the game
////        Field playersField = Game.class.getDeclaredField("players");
////        playersField.setAccessible(true);
////        ArrayList<Player> players = (ArrayList<Player>) playersField.get(game);
////        assertEquals(2, players.size(), "There should be 2 players");
////
////        assertEquals("Alice", players.get(0).getName(), "First player's name should be Alice");
////        assertEquals('A', players.get(0).getId(), "First player's ID should be 'A'");
////
////        assertEquals("Bob", players.get(1).getName(), "Second player's name should be Bob");
////        assertEquals('B', players.get(1).getId(), "Second player's ID should be 'B'");
////
////        Field playerCountField = Game.class.getDeclaredField("playerCount");
////        playerCountField.setAccessible(true);
////        int playerCount = playerCountField.getInt(game);
////        assertEquals(2, playerCount, "Player count should be 2");
////
////    } catch (Exception e) {
////        fail("Failed to invoke newGame method: " + e.getMessage());
////    }
////}
//
///**
// * Tests the loadGame method when the saved data file does not exist.
// * Verifies that the error is handled gracefully.
// */
//@Test
//public void testLoadGameFileNotFound() {
//    game = new Game();
//    // Ensure that the saved data file does not exist
//    File file = new File("savedData.json");
//    if (file.exists()) {
//        file.delete();
//    }
//
//    // Reset output stream
//    outContent.reset();
//
//    // Call loadGame
//    game.loadGame();
//
//    // Verify that an error message was printed
//    String output = outContent.toString();
//    assertTrue(output.contains("An error occured while loading"), "Error message should be printed when file is not found");
//}
//
///**
// * Tests the saveGame method with an invalid file path to simulate an IOException.
// * Verifies that the error is handled gracefully.
// */
//@Test
//public void testSaveGameIOException() {
//    game = new Game();
//    // Prepare test data
//    ArrayList<Player> testPlayers = new ArrayList<>();
//    Player player1 = new Player("Alice", 'A');
//    testPlayers.add(player1);
//
//    Map<Integer, String[]> testPropertyList = new HashMap<>();
//    testPropertyList.put(1, new String[]{"Mediterranean Avenue", "60", "2"});
//
//    // Redirect System.err to capture error messages
//    ByteArrayOutputStream errContent = new ByteArrayOutputStream();
//    System.setErr(new PrintStream(errContent));
//
//    // Simulate IOException by attempting to write to a directory
//    File file = new File("savedData.json");
//    file.mkdirs(); // Create a directory with the same name
//
//    // Call saveGame
//    game.saveGame(testPlayers, testPropertyList);
//
//    // Delete the directory
//    file.delete();
//
//    // Restore System.err
//    System.setErr(originalOut);
//
//    // Verify that an error message was printed
//    String errorOutput = errContent.toString();
//    assertTrue(errorOutput.contains("An error occured while saving"), "Error message should be printed when IOException occurs");
//}
//
///**
// * Tests the run method by simulating user input.
// * Verifies that the game starts and exits correctly.
// */
//@Test
//public void testRunMethod() {
//    // Simulate user input for run method
//    String simulatedInput = "4\n"; // Option 4: Exit the game
//    System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));
//
//    // Instantiate Game after redirecting System.in
//    game = new Game();
//
//    // Run the game
//    game.run();
//
//    // Verify that the game prints "Exiting the game."
//    String output = outContent.toString();
//    assertTrue(output.contains("Exiting the game."), "Game should print 'Exiting the game.' when option 4 is selected");
//}
//
//// Add more test methods as needed for various methods and game logic.
//}
