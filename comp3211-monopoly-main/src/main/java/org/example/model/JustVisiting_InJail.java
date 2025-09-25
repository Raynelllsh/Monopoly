package org.example.model;

import org.example.view.Text;
/**
 * Represents a Just Visiting/In Jail square in a game.
 * When a player lands on this square, they are considered to be just visiting
 * the jail. If the player is currently in jail, their jail time is set to 3 turns.
 */
public class JustVisiting_InJail extends Square {
    private Text text;

    /**
     * Constructs a JustVisiting_InJail object with the specified tile number.
     *
     * @param tileNumber the number of the tile associated with this Just Visiting/In Jail square
     */
    public JustVisiting_InJail(int tileNumber) {
        super(tileNumber);
    }

    /**
     * Executes the action that occurs when a player lands on this Just Visiting/In Jail square.
     * If the player is currently in jail, their jail time is set to 3 turns,
     * indicating they cannot make a move for that duration.
     *
     * @param player the player who landed on the Just Visiting/In Jail square
     */
    @Override
    public void land(Player player) {
        // If a player lands here, she/he is just visiting.
        if (player.isInJail()) {
            player.setJailTime(3); // Set jail time to 3 turns
            // cannot make a move for 3 turns
        }
        text.printCentered(player.getName() + " is just visiting jail.\n");
    }
}