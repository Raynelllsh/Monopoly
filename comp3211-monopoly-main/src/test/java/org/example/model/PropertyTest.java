package org.example.model;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import static org.junit.jupiter.api.Assertions.*;
/**
 * Unit tests for the Property class in the Monopoly game.
 */
class PropertyTest {
    private Property central;
    private Player player1;
    private Player player2;

    /**
     * Set up property and players for testing.
     */
    @BeforeEach
    void setUp() {
        central = new Property("Central", 800, 90, 2); // Property with price 800 and rent 90
        player1 = new Player("Patrick", 'A'); // Initial money assumed to be 1500
        player2 = new Player("Lizy", 'B'); // Initial money assumed to be 1500
    }

    /**
     * Test getting property's name.
     */
    @Test
    void testGetName() {
        assertEquals("Central", central.getName(), "Property getName() should return Central");
    }

    /**
     * Test setting property's name.
     */
    @Test
    void testSetName() {
        central.setName("Test Property");
        assertEquals("Test Property", central.getName(), "Property setName() should set the name to Test Property");
    }

    /**
     * Test getting property's price.
     */
    @Test
    void testGetPrice() {
        assertEquals(800, central.getPrice(), "Property getPrice() should return 800");
    }

    /**
     * Test setting property's price.
     */
    @Test
    void testSetPrice() {
        central.setPrice(1000);
        assertEquals(1000, central.getPrice(), "Property setPrice() should set the price to 1000");
    }

    /**
     * Test if property is bought.
     */
    @Test
    void testIsBought() {
        assertFalse(central.isBought(), "Property should not be bought initially");
        player1.addProperty(central);
        assertTrue(central.isBought(), "Property should be marked as bought after being purchased");
    }

    /**
     * Test setting property as bought.
     */
    @Test
    void testSetBought() {
        central.setBought(true);
        assertTrue(central.isBought(), "Property should be marked as bought after setBought(true)");
        central.setBought(false);
        assertFalse(central.isBought(), "Property should not be marked as bought after setBought(false)");
    }

    /**
     * Test getting property's rent.
     */
    @Test
    void testGetRent() {
        assertEquals(90, central.getRent(), "Property getRent() should return 90");
    }

    /**
     * Test setting property's rent.
     */
    @Test
    void testSetRent() {
        central.setRent(110);
        assertEquals(110, central.getRent(), "Property setRent() should set the rent to 110");
    }

    /**
     * Test getting property's owner.
     */
    @Test
    void testGetOwner() {
        assertNull(central.getOwner(), "Property should not have an owner initially");
        player1.addProperty(central);
        assertEquals(player1, central.getOwner(), "Property owner should be player1 after being purchased");
    }

    /**
     * Test setting property's owner.
     */
    @Test
    void testSetOwner() {
        central.setOwner(player2);
        assertEquals(player2, central.getOwner(), "Property setOwner() should set the owner to player2");
    }

    /**
     *
     */
    @Test
    void testToString(){
        String result = player1.toString();
        assertTrue(result.contains("Patrick"), "The output should contain Patrick");
        assertTrue(result.contains("1500"), "The output should contain 1500");
    }

    /**
     * Test landing on a property owned by another player and paying rent.
     */

    @Test
    void testLandOnOwnedProperty() {
        player2.addProperty(central);
        central.land(player1);
        assertEquals(1410, player1.getMoney(), "player1's money should decrease by the rent amount (90)");
        assertEquals(1590, player2.getMoney(), "player2's money should increase by the rent amount (90)");
    }

    /**
     * Test landing on an unowned property and choosing to buy it.
     */
    @Test
    void testLandOnUnownedPropertyAndBuy() {
        System.setIn(new ByteArrayInputStream("y\n".getBytes()));
        central.land(player1);
        assertTrue(central.isBought(), "Property should be bought after player1 chooses to buy it");
        assertEquals(player1, central.getOwner(), "Property owner should be player1 after purchase");
        assertEquals(700, player1.getMoney(), "player1's money should be reduced by the property's cost (800)");
    }

    /**
     * Test landing on an unowned property and choosing not to buy it.
     */
    @Test
    void testLandOnUnownedPropertyAndDeclineToBuy() {
        System.setIn(new ByteArrayInputStream("n\n".getBytes()));
        central.land(player1);
        assertFalse(central.isBought(), "Property should remain unbought if player1 chooses not to buy it");
        assertNull(central.getOwner(), "Property should not have an owner if not bought");
        assertEquals(1500, player1.getMoney(), "player1's money should remain unchanged since they did not buy the property");
    }

    /**
     * Test landing on a property when the player cannot afford to buy it.
     */
    @Test
    void testLandOnUnownedPropertyUnaffordable() {
        player1.setMoney(500);
        central.land(player1);
        assertFalse(central.isBought(), "Property should remain unbought if player1 cannot afford it");
        assertNull(central.getOwner(), "Property should not have an owner if player1 cannot afford it");
        assertEquals(500, player1.getMoney(), "player1's money should not change if they cannot afford the property");
    }

    /**
     * Test landing on own property.
     */
    @Test
    void testLandOnOwnProperty() {
        player1.addProperty(central);
        central.land(player1);
        assertEquals(player1, central.getOwner(), "Player's own the property");
        assertEquals(1500, player1.getMoney(), "player1's money should not change when landing on their own property");
    }

    /**
     * Test landing on a property with exact money to pay rent.
     */
    @Test
    void testLandOnOwnedPropertyWithExactMoney() {
        player2.addProperty(central);
        player1.setMoney(90);
        central.land(player1);
        assertEquals(0, player1.getMoney(), "player1's money should be 0 after paying the exact rent amount (90)");
        assertEquals(1590, player2.getMoney(), "player2's money should increase by the rent amount (90)");
    }

    /**
     * Test landing on a property when player cannot afford rent.
     */
    @Test
    void testLandOnOwnedPropertyCannotAffordRent() {
        player2.addProperty(central);
        player1.setMoney(50);
        central.land(player1);
        assertEquals(-1, player1.getMoney(), "player1's money should remain the same since they cannot afford the rent");
        assertEquals(1500, player2.getMoney(), "player2's money should not change since no rent was paid");
    }
}