package org.example.model;

import org.example.view.Text;

/**
 * Represents a Go To Jail square in a game.
 * When a player lands on this square, they are sent to jail,
 * which is indicated by setting the player's in-jail status to true.
 */
public class GoToJail extends Square {
    private Text text;
    private Square Jail; // Reference to the Jail square

    /**
     * Constructs a GoToJail object with the specified tile number.
     *
     * @param tileNumber the number of the tile associated with this Go To Jail square
     */
    public GoToJail(int tileNumber) {
        super(tileNumber);
    }

    /**
     * Executes the action that occurs when a player lands on this Go To Jail square.
     * This method sets the player's in-jail status to true, indicating that they
     * must go to jail and cannot take any further actions until released.
     *
     * @param player the player who landed on the Go To Jail square
     */
    @Override
    public void land(Player player) {
        text.printCentered("You have landed on Go To Jail!\n");
        text.printCentered("Your character shall now be moved into Jail!\n");
        text.printCentered("You must either pay the jail fee or roll doubles 3 times to get out\n");

        player.setInJail(true);
        player.setJailTime(3);// Set the player's in-jail status to true
        player.setPosition(5); // Uncomment if you want to set player's position to jail

    }
}