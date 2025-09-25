package org.example.model;

import org.example.view.Text;

/**
 * Represents an Income Tax square in a game.
 * When a player lands on this square, they must pay 10% of their bank balance
 * as tax, rounded down to the nearest multiple of 10.
 */
public class IncomeTax extends Square {
    /**
     *
     */
    public static final double DOUBLE = 0.1;
    private Text text = new Text(); // Text object for displaying messages

    /**
     * Constructs an IncomeTax object with the specified tile number.
     *
     * @param tileNumber the number of the tile associated with this Income Tax square
     */
    public IncomeTax(int tileNumber) {
        super(tileNumber);
    }

    /**
     * Executes the action that occurs when a player lands on this Income Tax square.
     * This method calculates the tax amount as 10% of the player's current money,
     * rounds it down to the nearest multiple of 10, and deducts it from the player's balance.
     *
     * @param player the player who landed on the Income Tax square
     */
    @Override
    public void land(Player player) {
        text.printCentered("You have landed on INCOME TAX SQUARE\n");
        text.printCentered("You lose 10% of your bank balance as tax\n");
        int taxAmount = (int) (player.getMoney() * DOUBLE);
        // Round down to the nearest multiple of 10
        taxAmount = (taxAmount / 10) * 10;
        player.setMoney(player.getMoney() - taxAmount);
        text.printCentered("Your Remaining Bank Balance: " + player.getMoney() + "\n");
    }
}
