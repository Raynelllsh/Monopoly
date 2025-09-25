package org.example;

import org.example.controller.Game;
import org.example.model.GameBoard;
import org.example.model.Player;
import org.example.model.Property;
/**
 * The Main class serves as the entry point for the game application.
 * It initializes the game by creating an instance of the Game class
 * and starting the game loop.
 */
public class Main {
    /**
     * The main method is the entry point of the Java application.
     *
     * @param args command-line arguments passed to the application (not used)
     */
    public static void main(String[] args) {
        Game game = new Game(); // Create a new instance of the Game class
        game.run(); // Start the game
    }
}
