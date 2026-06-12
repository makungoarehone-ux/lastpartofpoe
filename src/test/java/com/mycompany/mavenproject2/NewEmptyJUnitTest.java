/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.mavenproject2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

/**
 *
 * @author makun
 */
public class NewEmptyJUnitTest {
    
   


    
    private Message message1;
    private Message message2;
    private Message message3;
    private Message message4;
    private Message message5;

    @BeforeEach
    public void setUp() {
        // Message 1 — Recipient: +27834557896 | Flag: Sent
        message1 = new Message(1, "+27834557896", "Did you get the cake?");

        // Message 2 — Recipient: +27838884567 | Flag: Stored
        message2 = new Message(2, "+27838884567", "Where are you? You are late! I have asked you to be on time.");

        // Message 3 — Recipient: +27834484567 | Flag: Disregard
        message3 = new Message(3, "+27834484567", "Yohoooo, I am at your gate.");

        // Message 4 — Developer: 0838884567 | Flag: Sent
        message4 = new Message(4, "0838884567", "It is dinner time !");

        // Message 5 — Recipient: +27838884567 | Flag: Stored
        message5 = new Message(5, "+27838884567", "Ok, I am leaving without you.");
    }

    // -----------------------------------------------------------------------
    // checkMessageID() tests
    // -----------------------------------------------------------------------
    @Test
    public void testCheckMessageIDValid() {
        assertTrue(message1.checkMessageID());
    }

    @Test
    public void testCheckMessageIDIsNotMoreThan10Characters() {
        assertTrue(message1.getMessageID().length() <= 10);
    }

    // -----------------------------------------------------------------------
    // checkRecipientCell() tests
    // -----------------------------------------------------------------------
    @Test
    public void testCheckRecipientCellValidInternational() {
        // Create message with international number
    Message message = new Message(1, "+27834557896", "Did you get the cake?");
    
    // Get the actual result
    String result = message.checkRecipientCell();
    
    // Print what it actually returns (for debugging)
    System.out.println("Actual result: '" + result + "'");
    
    // Test passes if result equals "Valid"
    assertEquals("Valid", result);
    }

    @Test
    public void testCheckRecipientCellValidLocal() {
        assertEquals("Valid", message4.checkRecipientCell());
    }

    @Test
    public void testCheckRecipientCellInvalidFormat() {
        Message badMessage = new Message(6, "8341234567", "Test message");
        assertEquals("Error: Recipient number must start with an international code (+) or 0 for local numbers",
                badMessage.checkRecipientCell());
    }

    @Test
    public void testCheckRecipientCellTooLong() {
        Message badMessage = new Message(6, "+278341234567890", "Test message");
        assertEquals("Error: Recipient number exceeds 10 characters",
                badMessage.checkRecipientCell());
    }

    // -----------------------------------------------------------------------
    // createMessageHash() tests
    // -----------------------------------------------------------------------
    @Test
    public void testMessageHashNotNull() {
        assertNotNull(message1.getMessageHash());
    }

    @Test
    public void testMessageHashContainsColon() {
        assertTrue(message1.getMessageHash().contains(":"));
    }

    @Test
    public void testMessageHashHasThreeParts() {
        assertEquals(3, message1.getMessageHash().split(":").length);
    }

    @Test
    public void testMessageHashIsUpperCase() {
        String hash = message1.getMessageHash();
        assertEquals(hash.toUpperCase(), hash);
    }

    @Test
    public void testMessageHashContainsMessageNumber() {
        assertTrue(message1.getMessageHash().contains(":1:"));
    }

    
    // generateMessageID() tests
    
    @Test
    public void testGeneratedMessageIDIsNumeric() {
        assertTrue(message1.getMessageID().matches("\\d+"));
    }

    @Test
    public void testGeneratedMessageIDLength() {
        assertEquals(10, message1.getMessageID().length());
    }

    
    // returnTotalMessages() tests
    
    @Test
    public void testReturnTotalMessagesIsNonNegative() {
        assertTrue(Message.returnTotalMessages() >= 0);
    }

    
    // printMessages() tests
    
    @Test
    public void testPrintMessagesReturnsString() {
        assertNotNull(Message.printMessages());
    }

    
    // Getters tests
    
    @Test
    public void testGetRecipient() {
        assertEquals("+27834557896", message1.getRecipient());
    }

    @Test
    public void testGetMessageText() {
        assertEquals("Did you get the cake?", message1.getMessageText());
    }

    @Test
    public void testGetSenderNullByDefault() {
        assertNull(message1.getSender());
    }

    @Test
    public void testSetSender() {
        message1.setSender("User");
        assertEquals("User", message1.getSender());
    }
}


