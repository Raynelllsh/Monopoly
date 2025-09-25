//package org.example.model;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import java.util.ArrayList;
//
//import static org.junit.jupiter.api.Assertions.*;
//
///**
// * Unit tests for the Player class in the Monopoly game.
// */
//class PlayerTest {
//    private Property central;
//    private Player p1;
//    private Player p2;
//
//    /**
//     * Set up property and players for testing
//     */
//    @BeforeEach
//    void setUp() {
//        central = new Property("Central", 800, 90, 2); // Property with price 800 and rent 90
//        p1 = new Player("Patrick", 'A'); // Initial money assumed to be 1500
//        p2 = new Player("Lizy", 'B'); // Initial money assumed to be 1500
//    }
//
//    /**
//     * Test getting player's name.
//     */
//    @Test
//    void getName() {
//        assertEquals("Patrick", p1.getName(), "p1 getName() should return Patrick");
//        assertEquals("Lizy", p2.getName(), "p2 getName() should return Lizy");
//    }
//
//    /**
//     * Test getting player's ID.
//     */
//    @Test
//    void getId() {
//        assertEquals('A', p1.getId(), "p1 getId() should return 'A'");
//        assertEquals('B', p2.getId(), "p2 getId() should return 'B'");
//    }
//
//    /**
//     * Test setting player's name.
//     */
//    @Test
//    void setName() {
//        p1.setName("Harry");
//        assertEquals("Harry", p1.getName(), "p1 setName() should set the name to Harry");
//    }
//
//    /**
//     * Test getting and setting player's position.
//     */
//    @Test
//    void getAndSetPosition() {
//        assertEquals(0, p1.getPosition(), "p1 initial position should be 0");
//        p1.setPosition(9);
//        assertEquals(9, p1.getPosition(), "p1 setPosition() should set the position to 9");
//    }
//
//    /**
//     * Test getting player's money.
//     */
//    @Test
//    void getMoney() {
//        assertEquals(1500, p1.getMoney(), "p1 initial money should be 1500");
//    }
//
//    /**
//     * Test setting player's money.
//     */
//    @Test
//    void setMoney() {
//        p1.setMoney(2000);
//        assertEquals(2000, p1.getMoney(), "p1 setMoney() should set the money to 2000");
//    }
//
//    /**
//     * Test if player is in jail.
//     */
//    @Test
//    void isInJail() {
//        assertFalse(p1.isInJail(), "p1 should not be in jail initially");
//    }
//
//    /**
//     * Test setting player in jail.
//     */
//    @Test
//    void setInJail() {
//        p1.setInJail(true);
//        assertTrue(p1.isInJail(), "p1 should be in jail after setInJail(true)");
//    }
//
//    /**
//     * Test getting properties owned by the player.
//     */
//    @Test
//    void getPropertiesOwned() {
//        assertEquals(new ArrayList<>(), p1.getPropertiesOwned(), "p1 should not own any properties initially");
//    }
//
//    /**
//     * Test if player is bankrupt.
//     */
//    @Test
//    void isBankrupt() {
//        assertFalse(p1.isBankrupt(), "p1 should not be bankrupt initially");
//    }
//
//    /**
//     * Test setting player to bankrupt.
//     */
//    @Test
//    void setBankrupt() {
//        p1.setBankrupt(true);
//        assertTrue(p1.isBankrupt(), "p1 should be bankrupt after setBankrupt(true)");
//    }
//
//    /**
//     * Test adding a property to player's owned properties.
//     */
//    @Test
//    void addProperty() {
//        p1.addProperty(central);
//        assertTrue(p1.checkPropertyOwned(central), "p1 should own Central after addProperty()");
//        assertEquals(p1, central.getOwner(), "Central's owner should be p1");
//        assertTrue(central.isBought(), "Central should be marked as bought");
//    }
//
//    /**
//     * Test checking if a property is owned by a player.
//     */
//    @Test
//    void checkPropertyOwned() {
//        p1.addProperty(central);
//        assertFalse(p2.checkPropertyOwned(central), "p2 should not own Central");
//        assertTrue(p1.checkPropertyOwned(central), "p1 should own Central");
//    }
//
//    /**
//     * Test making a player bankrupt and verifying property transfer.
//     */
//    @Test
//    void makeBankrupt() {
//        p1.addProperty(central);
//        assertTrue(p1.checkPropertyOwned(central), "p1 should own Central before bankruptcy");
//        assertEquals(p1, central.getOwner(), "Central's owner should be p1 before bankruptcy");
//        assertTrue(central.isBought(), "Central should be marked as bought before bankruptcy");
//        p1.setMoney(0);
//        p1.makeBankrupt();
//        assertTrue(p1.isBankrupt(), "p1 should be bankrupt after makeBankrupt()");
//        assertFalse(p1.checkPropertyOwned(central), "p1 should no longer own Central after bankruptcy");
//        assertNull(central.getOwner(), "Central should have no owner after p1 goes bankrupt");
//        assertFalse(central.isBought(), "Central should not be marked as bought after p1 goes bankrupt");
//    }
//
//    /**
//     * Test moving the player around the board and receiving salary after passing Go.
//     */
//    @Test
//    void move() {
//        assertEquals(1500, p1.getMoney(), "p1 initial money should be 1500");
//        assertEquals(0, p1.getPosition(), "p1 initial position should be 0");
//        p1.setPosition(5);
//        p1.move(10, 20);
//        assertEquals(15, p1.getPosition(), "p1 should be at position 15 after moving 10 spaces from position 5");
//        p1.move(6, 20);
//        assertEquals(3000, p1.getMoney(), "p1 should receive salary after passing Go");
//    }
//
//    /**
//     * Test setting jail time for the player.
//     */
//    @Test
//    void setJailTime() {
//        p2.setJailTime(3);
//        assertEquals(3, p2.getJailTime(), "p2 jail time should be set to 3");
//    }
//
//    /**
//     * Test getting jail time for the player.
//     */
//    @Test
//    void getJailTime() {
//        assertEquals(0, p1.getJailTime(), "p1 initial jail time should be 0");
//    }
//
//    /**
//     * Test getting the player out of jail.
//     */
//    @Test
//    void getOutJail() {
//        p1.setInJail(true);
//        p1.getOutJail();
//        assertEquals(0, p1.getJailTime(), "p1 jail time should be 0 after getting out of jail");
//        assertFalse(p1.isInJail(), "p1 should not be in jail after getting out");
//    }
//}


package org.example.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Player class.
 * This class contains various tests to verify the correct functionality of the Player class.
 */
class PlayerTest {
    private Property central;
    private Player p1;
    private Player p2;

    /**
     * Set up property and players for testing
     */
    @BeforeEach
    void setUp() {
        central = new Property("Central", 800, 80, 2); // Property with price 800
        p1 = new Player("Patrick", 'A'); // Initial money assumed to be 1500
        p2 = new Player("Lizy", 'B'); // Initial money assumed to be 1500
    }

    /**
     * Test getting player's name.
     */
    @Test
    void getName() {
        assertEquals("Patrick", p1.getName(), "p1 getName() should return Patrick");
        assertEquals("Lizy", p2.getName(), "p2 getName() should return Lizy");
    }

    /**
     * Test getting player's ID.
     */
    @Test
    void getId() {
        assertEquals('A', p1.getId(), "p1 getId() should return 'A'");
        assertEquals('B', p2.getId(), "p2 getId() should return 'B'");
    }

    /**
     * Test setting player's name.
     */
    @Test
    void setName() {
        p1.setName("Harry");
        assertEquals("Harry", p1.getName(), "p1 setName() should set the name to Harry");
    }

    /**
     * Test getting and setting player's position.
     */
    @Test
    void getAndSetPosition() {
        assertEquals(0, p1.getPosition(), "p1 initial position should be 0");
        p1.setPosition(9);
        assertEquals(9, p1.getPosition(), "p1 setPosition() should set the position to 9");
    }

    /**
     * Test getting player's money.
     */
    @Test
    void getMoney() {
        assertEquals(1500, p1.getMoney(), "p1 initial money should be 1500");
    }

    /**
     * Test setting player's money.
     */
    @Test
    void setMoney() {
        p1.setMoney(2000);
        assertEquals(2000, p1.getMoney(), "p1 setMoney() should set the money to 2000");
    }

    /**
     * Test if player is in jail.
     */
    @Test
    void isInJail() {
        assertFalse(p1.isInJail(), "p1 should not be in jail initially");
    }

    /**
     * Test setting player in jail.
     */
    @Test
    void setInJail() {
        p1.setInJail(true);
        assertTrue(p1.isInJail(), "p1 should be in jail after setInJail(true)");
    }

    /**
     * Test getting properties owned by the player.
     */
    @Test
    void getPropertiesOwned() {
        assertEquals(new ArrayList<>(), p1.getPropertiesOwned(), "p1 should not own any properties initially");
    }

    /**
     * Test if player is bankrupt.
     */
    @Test
    void isBankrupt() {
        assertFalse(p1.isBankrupt(), "p1 should not be bankrupt initially");
    }

    /**
     * Test setting player to bankrupt.
     */
    @Test
    void setBankrupt() {
        p1.setBankrupt(true);
        assertTrue(p1.isBankrupt(), "p1 should be bankrupt after setBankrupt(true)");
    }

    /**
     * Test adding a property to player's owned properties.
     */
    @Test
    void addProperty() {
        p1.addProperty(central);
        assertTrue(p1.checkPropertyOwned(central), "p1 should own Central after addProperty()");
        assertEquals(p1, central.getOwner(), "Central's owner should be p1");
        assertTrue(central.isBought(), "Central should be marked as bought");
    }

    /**
     * Test checking if a property is owned by a player.
     */
    @Test
    void checkPropertyOwned() {
        p1.addProperty(central);
        assertFalse(p2.checkPropertyOwned(central), "p2 should not own Central");
        assertTrue(p1.checkPropertyOwned(central), "p1 should own Central");
    }

    /**
     * Test making a player bankrupt and verifying property transfer.
     */
    @Test
    void makeBankrupt() {
        p1.addProperty(central);
        assertTrue(p1.checkPropertyOwned(central), "p1 should own Central before bankruptcy");
        assertEquals(p1, central.getOwner(), "Central's owner should be p1 before bankruptcy");
        assertTrue(central.isBought(), "Central should be marked as bought before bankruptcy");
        p1.setMoney(0);
        p1.makeBankrupt();
        assertTrue(p1.isBankrupt(), "p1 should be bankrupt after makeBankrupt()");
        assertFalse(p1.checkPropertyOwned(central), "p1 should no longer own Central after bankruptcy");
        assertNull(central.getOwner(), "Central should have no owner after p1 goes bankrupt");
        assertFalse(central.isBought(), "Central should not be marked as bought after p1 goes bankrupt");
    }

    /**
     * Test moving the player around the board and receiving salary after passing Go.
     */
    @Test
    void move() {
        assertEquals(1500, p1.getMoney(), "p1 initial money should be 1500");
        assertEquals(0, p1.getPosition(), "p1 initial position should be 0");
        p1.setPosition(5);
        p1.move(10, 20);
        assertEquals(15, p1.getPosition(), "p1 should be at position 15 after moving 10 spaces from position 5");
        p1.move(6, 20);
        assertEquals(3000, p1.getMoney(), "p1 should receive salary after passing Go");
    }

    /**
     * Test setting jail time for the player.
     */
    @Test
    void setJailTime() {
        p2.setJailTime(3);
        assertEquals(3, p2.getJailTime(), "p2 jail time should be set to 3");
    }

    /**
     * Test getting jail time for the player.
     */
    @Test
    void getJailTime() {
        assertEquals(0, p1.getJailTime(), "p1 initial jail time should be 0");
    }

    /**
     * Test getting the player out of jail.
     */
    @Test
    void getOutJail() {
        p1.setInJail(true);
        p1.getOutJail();
        assertEquals(0, p1.getJailTime(), "p1 jail time should be 0 after getting out of jail");
        assertFalse(p1.isInJail(), "p1 should not be in jail after getting out");
    }
}
