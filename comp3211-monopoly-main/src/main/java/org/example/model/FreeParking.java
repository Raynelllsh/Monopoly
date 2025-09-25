package org.example.model;

import org.example.view.Text;
/**
 * Represents a Free Parking square in a game.
 * When a player lands on this square, nothing happens,
 * and the turn passes to the next player.
 */
public class FreeParking extends Square {
    private Text text;

    /**
     * Constructs a FreeParking object with the specified tile number.
     *
     * @param tileNumber the number of the tile associated with this Free Parking square
     */
    public FreeParking(int tileNumber) {
        super(tileNumber);
        this.text = new Text(); // Initialize the Text object for displaying messages
    }

    /**
     * Executes the action that occurs when a player lands on this Free Parking square.
     * This method informs the player that nothing happens and that their turn will
     * pass to the next player.
     *
     * @param player the player who landed on the Free Parking square
     */
    @Override
    public void land(Player player) {
        text.printCentered("You have landed on Free Parking, nothing happens and turn goes to next player.\n");
        // Nothing happens and turn goes to next player
    }
}