package org.example.model;

/**
 * Represents an abstract square on the game board.
 * Each square has a tile number and defines an action
 * that occurs when a player lands on it.
 */
public abstract class Square {
    private int tileNumber; // The number associated with this square

    /**
     * Constructs a Square object with the specified tile number.
     *
     * @param tileNumber the number of the tile associated with this square
     */
    public Square(int tileNumber) {
        this.tileNumber = tileNumber;
    }

    /**
     * Returns the tile number of this square.
     *
     * @return the tile number as an integer
     */
    public int getTileNumber() {
        return tileNumber;
    }

    /**
     * Abstract method that must be implemented by subclasses.
     * This method defines the action that occurs when a player lands on this square.
     *
     * @param player the player who landed on this square
     */
    public abstract void land(Player player);
}