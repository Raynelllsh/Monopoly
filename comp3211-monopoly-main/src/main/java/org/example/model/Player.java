package org.example.model;

import org.example.view.Text;
import java.util.ArrayList;
/**
 * Represents a player in the game.
 * Each player has a name, an ID, a position on the board,
 * a bank balance, and can own properties. The player can also be
 * in jail or bankrupt.
 */
public class Player {
    private String name; // The player's name
    private char id; // The player's identifier
    private int position; // The player's current position on the board
    private int money; // The amount of money the player has
    private boolean inJail; // Indicates if the player is in jail
    private ArrayList<Property> propertiesOwned; // List of properties owned by the player
    private int jailTime; // Number of turns the player must remain in jail
    private boolean bankrupt; // Indicates if the player is bankrupt

    private Text text = new Text(); // Text object for displaying messages

    /**
     * Constructs a Player object with the specified name and ID.
     *
     * @param name the name of the player
     * @param id   the identifier for the player (e.g., 'A', 'B', etc.)
     */
    public Player(String name, char id) {
        this.name = name;
        this.id = id;
        this.position = 0; // Starting position (typically "Go")
        this.money = 1500; // Starting money
        this.inJail = false; // Not in jail initially
        this.propertiesOwned = new ArrayList<>();
        this.jailTime = 0;
        this.bankrupt = false;
    }
    /**
     * Returns the name of the player.
     *
     * @return the player's name
     */
    public String getName() {
        return this.name;
    }

    /**
     * Sets a new name for the player.
     *
     * @param name the new name to assign to the player
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the identifier of the player.
     *
     * @return the player's ID character
     */
    public char getId() {
        return this.id;
    }

    /**
     * Sets a new identifier for the player.
     *
     * @param id the new ID character to assign to the player
     */
    public void setId(char id) { // Fixed setter to accept an argument
        this.id = id;
    }

    /**
     * Returns the current position of the player on the board.
     *
     * @return the player's current position as an integer
     */
    public int getPosition() {
        return this.position;
    }

    /**
     * Sets a new position for the player on the board.
     *
     * @param position the new position to assign to the player
     */
    public void setPosition(int position) {
        this.position = position;
    }

    /**
     * Returns the amount of money that the player currently has.
     *
     * @return the player's current money as an integer
     */
    public int getMoney() {
        return this.money;
    }

    /**
     * Sets a new amount of money for the player.
     *
     * @param money the new amount of money to assign to the player
     */
    public void setMoney(int money) {
        this.money = money;
    }

    /**
     * Checks if the player is currently in jail.
     *
     * @return true if the player is in jail, false otherwise
     */
    public boolean isInJail() {
        return this.inJail;
    }

    /**
     * Sets whether or not the player is in jail.
     *
     * @param inJail true to mark as in jail, false otherwise
     */
    public void setInJail(boolean inJail) {
        text.printCentered(this.name + " is now in jail.\n");
        this.inJail = inJail;
    }

    /**
     * Returns a list of properties owned by the player.
     *
     * @return an ArrayList of Property objects owned by the player
     */
    public ArrayList<Property> getPropertiesOwned() {
        return propertiesOwned;
    }

    /**
     * Sets a new list of properties owned by the player.
     *
     * @param propertiesOwned an ArrayList of Property objects to assign to the player
     */
    public void setPropertiesOwned(ArrayList<Property> propertiesOwned) {
        this.propertiesOwned = propertiesOwned;
    }

    /**
     * Checks if the player is bankrupt.
     *
     * @return true if the player is bankrupt, false otherwise
     */
    public boolean isBankrupt() {
        return bankrupt;
    }

    /**
     * Sets whether or not the player is bankrupt.
     *
     * @param bankrupt true to mark as bankrupt, false otherwise
     */
    public void setBankrupt(boolean bankrupt) {
        this.bankrupt = bankrupt;
    }

    /**
     * Adds a property to the player's list of owned properties.
     *
     * @param property the property to be added to the player's ownership
     */
    public void addProperty(Property property) {
        if (checkPropertyOwned(property)) {
            text.printCentered(property.getName() + " is already owned by " + this.name + ". No need to add " + property.getName() + " again.");
        } else {
            this.propertiesOwned.add(property);
            property.setOwner(this);
            property.setBought(true); // Mark property as bought
        }
    }

    /**
     * Checks if a certain property is owned by the player.
     *
     * @param property the property to check ownership for
     * @return true if owned, false otherwise
     */
    public boolean checkPropertyOwned(Property property) {
        return this.propertiesOwned.contains(property);
    }

    /**
     * Handles bankruptcy for the player. If the player's money is zero or less,
     * they are marked as bankrupt and all their properties are released.
     */
    public void makeBankrupt() {
        if (this.getMoney() <= 0) {
            this.bankrupt = true;
            for (Property property : propertiesOwned) {
                property.setOwner(null); // Remove ownership
                property.setBought(false); // Mark as not bought
            }
            propertiesOwned.clear(); // Clear the list of owned properties
            text.printCentered(this.getName() + " has been bankrupt, all properties owned by " + this.getName() + " are released.");
        } else {
            text.printCentered(this.getName() + "'s money is not 0, " + this.getName() + " cannot be bankrupt.");
        }
    }

    /**
     * Moves the player forward by a specified number of steps on the game board.
     * If passing "Go", the player earns $1500.
     *
     * @param steps      number of steps to move forward
     * @param boardSize  size of the game board to wrap around correctly
     */
    public void move(int steps, int boardSize) {
        if (this.position + steps >= boardSize) { // Earn money if passing "Go"
            this.money += 1500;
            text.printCentered("You earned $1500\n");
            text.printCentered("Your new balance is " + this.getMoney() + "\n");
        }
        this.position = (this.position + steps) % boardSize; // Update position with wrap-around logic
    }

    /**
     * Sets the jail time for the player and handles their release from jail if applicable.
     *
     * @param jailTime number of turns to remain in jail
     */
    public void setJailTime(int jailTime) {
        this.jailTime = jailTime;
    }

    /**
     * Returns the current jail time for the player.
     *
     * @return current jail time in turns
     */
    public int getJailTime() {
        return this.jailTime;
    }

    /**
     * Releases the player from jail, resetting their jail status and time.
     */
    public void getOutJail() {
        this.jailTime = 0;
        this.inJail = false;
    }

    /**
     * Returns a string representation of the player's current state.
     *
     * @return string representation of Player object including all relevant fields
     */
    @Override
    public String toString() {
        return "Player { " +
                "name='" + name + '\'' +
                ", position=" + position +
                ", money=" + money +
                ", inJail=" + inJail +
                ", propertiesOwned=" + propertiesOwned +
                ", jailTime=" + jailTime +
                ", bankrupt=" + bankrupt +
                " }";
    }
}