package org.example.model;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the IncomeTax class in the Monopoly game.
 */
class IncomeTaxTest {
    private Player p1;
    private Player p2;
    private IncomeTax tax;

    /**
     * Initialized all the players and tax
     */
    @BeforeEach
    void setUp() {
        p1 = new Player("Harry", 'A');
        p2 = new Player("Lilly", 'B');
        tax = new IncomeTax(4); // Initialize with a placeholder value
    }

    /**
     * Test Case 1: Harry will pay the tax.
     */
    @Test
    void payTaxTest_Harry() {
        // Act
        tax.land(p1);
        // Assert: Harry should pay 10% of 1500, which is 150 (rounded down)
        assertEquals(1350, p1.getMoney(), "Player Harry should have 1350 after tax payment.");
    }

    /**
     * Test Case 2: Lilly will pay the tax.
     */
    @Test
    void payTaxTest_Lilly() {
        // Set new money for Lilly
        p2.setMoney(1570);
        tax.land(p2);
        // Assert: Lilly should pay 10% of 1570, which is 157 (rounded down to 150)
        assertEquals(1420, p2.getMoney(), "Player Lilly should have 1420 after tax payment.");
    }

    /**
     * Test Case 3: Lilly tax payment when she has 0 money.
     */
    @Test
    void payTaxWithZeroMoney() {
        // Set initial money to zero
        p2.setMoney(0);
        // Act
        tax.land(p2);
        // Assert: Lilly should still have 0 after tax payment
        assertEquals(0, p2.getMoney(), "Player Lilly should still have 0 after tax payment.");
    }

    /**
     * Test Case 4: Harry tax payment when he has 1350 money.
     */
    @Test
    void payTaxWithExactTaxAmount() {
        // Set initial money equal to the expected amount after tax
        p1.setMoney(1350);
        // Act
        tax.land(p1);
        // Assert: Harry pays 10% of 1350, which is exactly 135 but round down to multiple of 10 would be 130
        assertEquals(1220, p1.getMoney(), "Player Harry should have 1215 after paying exact tax.");
    }

    /**
     * Test Case 5: Harry and Lilly tax payment when they had 2000 and 3000.
     */
    @Test
    void multiplePlayersPayTax() {
        // Arrange
        p1.setMoney(2000);
        p2.setMoney(3000);
        // Act
        tax.land(p1); // 10% of 2000 = 200
        tax.land(p2); // 10% of 3000 = 300
        // Assert for player 1
        assertEquals(1800, p1.getMoney(), "Player Harry should have 1800 after tax payment.");
        // Assert for player 2
        assertEquals(2700, p2.getMoney(), "Player Lilly should have 2700 after tax payment.");
    }
}
