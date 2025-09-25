package org.example.model;

import org.example.view.Text;
import java.util.Random;
/**
 * Represents a Chance square in a game where players can gain or lose money.
 * When a player lands on this square, they may randomly earn an amount
 * up to HKD 200 or lose an amount up to HKD 300. The amounts are always
 * multiples of 10.
 */
public class Chance extends Square {
    /**
     * The upper bound for generating random gain amounts.
     * This constant is used to generate random integers in the range of 0 to 20,
     * which are then multiplied by 10 to yield possible gain amounts from
     * HKD 0 to HKD 200.
     */
    public static final int BOUND = 21;

    /**
     * The upper bound for generating random loss amounts.
     * This constant is used to generate random integers in the range of 0 to 30,
     * which are then multiplied by 10 to yield possible loss amounts from
     * HKD 0 to HKD 300.
     */
    public static final int BOUND1 = 31;

    private Random random;
    private Text text = new Text();

    /**
     * Constructs a Chance object with the specified tile number.
     *
     * @param tileNumber the number of the tile associated with this Chance square
     */
    public Chance(int tileNumber) {
        super(tileNumber);
        this.random = new Random();
    }

    /**
     * Executes the action that occurs when a player lands on this Chance square.
     * The player randomly gains or loses an amount of money, which is a multiple of 10.
     * The maximum gain is HKD 200 and the maximum loss is HKD 300.
     *
     * @param player the player who landed on the Chance square
     */
    @Override
    public void land(Player player) {
        boolean isGain = random.nextBoolean(); // Randomly decide if it's gain or loss
        int amount;
        text.printCentered("Landed on Chance\n");

        if (isGain) {
            // Gain a random amount (multiple of 10) up to HKD 200
            amount = (random.nextInt(BOUND) * 10); // Generates values from 0 to 200
            text.printCentered("Lucky! You earned " + amount + "\n");
            player.setMoney(player.getMoney() + amount);
            text.printCentered("Your balance is now " + player.getMoney() + "\n");
        } else {
            // Lose a random amount (multiple of 10) up to HKD 300
            amount = (random.nextInt(BOUND1) * 10); // Generates values from 0 to 300
            text.printCentered("Unfortunate! You lost " + amount + "\n");
            player.setMoney(player.getMoney() - amount);
            text.printCentered("Your balance is now " + player.getMoney() + "\n");
        }
    }
}