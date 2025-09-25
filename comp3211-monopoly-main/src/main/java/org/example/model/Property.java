package org.example.model;

import org.example.view.Text;
import java.util.Scanner;
/**
 * Represents a property square in the game.
 * Each property has a name, price, rent amount, ownership status,
 * and an associated owner. Players can buy properties or pay rent
 * if they land on a property owned by another player.
 */
public class Property extends Square {
    private String name; // The name of the property
    private int price; // The purchase price of the property
    private boolean bought; // Indicates if the property has been bought
    private int rent; // The rent amount for the property
    private transient Player owner; // The player who owns the property
    private Text text; // Text object for displaying messages

    /**
     * Constructs a Property object with the specified attributes.
     *
     * @param name      the name of the property
     * @param price     the price of the property
     * @param rent      the rent amount for the property
     * @param tileNumber the tile number associated with this property
     */
    public Property(String name, int price, int rent, int tileNumber) {
        super(tileNumber);
        this.name = name;
        this.price = price;
        this.bought = false;
        this.rent = rent;
        this.owner = null;
        text = new Text();
    }

    /**
     * Returns the name of the property.
     *
     * @return the property's name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets a new name for the property.
     *
     * @param name the new name to assign to the property
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the price of the property.
     *
     * @return the property's price
     */
    public int getPrice() {
        return price;
    }

    /**
     * Sets a new price for the property.
     *
     * @param price the new price to assign to the property
     */
    public void setPrice(int price) {
        this.price = price;
    }

    /**
     * Checks if the property has been bought.
     *
     * @return true if bought, false otherwise
     */
    public boolean isBought() {
        return bought;
    }

    /**
     * Sets whether or not the property has been bought.
     *
     * @param bought true to mark as bought, false otherwise
     */
    public void setBought(boolean bought) {
        this.bought = bought;
    }

    /**
     * Returns the rent amount for the property.
     *
     * @return the property's rent amount
     */
    public int getRent() {
        return rent;
    }

    /**
     * Sets a new rent amount for the property.
     *
     * @param rent the new rent amount to assign to the property
     */
    public void setRent(int rent) {
        this.rent = rent;
    }

    /**
     * Returns the player who owns this property.
     *
     * @return the owner of the property, or null if not owned
     */
    public Player getOwner() {
        return owner;
    }

    /**
     * Sets a new owner for this property.
     *
     * @param owner the player who will own this property
     */
    public void setOwner(Player owner) {
        this.owner = owner;
    }

    /**
     * Returns a string representation of this Property object.
     *
     * @return string representation including name, status, price, rent, and owner information
     */
    @Override
    public String toString() {
        return "Property { " +
                "name='" + name + '\'' +
                ", bought=" + bought +
                ", price=" + price +
                ", rent=" + rent +
                ", owner=" + (owner != null ? owner.getName() : "None") +
                " }";
    }

    /**
     * Executes actions when a player lands on this Property square.
     * If owned by another player, it handles paying rent. If not owned,
     * it offers to sell it to the player if they can afford it.
     *
     * @param player the player who landed on this Property square
     */
    @Override
    public void land(Player player) {
        text.printCentered("You have landed on: " + this.getName() + "\n");
        if (this.isBought() && !(player.checkPropertyOwned(this))) {
            text.printCentered("This property is bought by another player and you must pay the rent.\n");
            text.printCentered("You must pay " + this.owner.getName() + " " + this.getRent() + "\n");
            if (player.getMoney() >= this.getRent()) {
                player.setMoney(player.getMoney() - this.getRent());
                this.getOwner().setMoney(this.getOwner().getMoney() + this.getRent()); // Pay rent to owner
            } else {
                text.printCentered("You do not have enough money to pay for the rent.\n");
                player.setMoney(-1);
                player.makeBankrupt();
                // Optionally give option to declare bankruptcy here
            }
        } else {
            if (!(player.checkPropertyOwned(this))) {
                Scanner sc = new Scanner(System.in);
                if (player.getMoney() >= this.getPrice()) {
                    text.printCentered("Do you want to buy " + this.getName() + " for " + this.getPrice() + "? y/n\n");
                    text.printCentered("");
                    String input = sc.nextLine();
                    while (!input.equalsIgnoreCase("y") && !input.equalsIgnoreCase("n")) {
                        text.printCentered("Invalid input. Please enter 'y' for yes or 'n' for no.\n");
                        text.printCentered("");
                        input = sc.nextLine();
                    }
                    if (input.equalsIgnoreCase("y")) {
                        player.setMoney(player.getMoney() - this.getPrice());
                        player.addProperty(this);
                        text.printCentered(this.getName() + " purchased successfully.\n");
                    } else {
                        text.printCentered("You did not choose to buy this property.\n");
                    }
                } else {
                    text.printCentered("You cannot afford to buy the property.\n");
                }
            } else {
                text.printCentered("You already own the property\n");
            }
        }
    }
}
