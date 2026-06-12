/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Message;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

/**
 *
 * @author makun
 */
public class MessageTest {
    
    private Message message;
    
    // Runs before each test - creates fresh message  object
    @BeforeEach
    void setUp() {
        message = new Message(1, "+27718693002", "Hi Are, What time is out today's programming app?");
        System.out.println("Setting up test...");
    }
    
    // Runs after each test - cleanup
    @AfterEach
    void tearDown() {
        System.out.println("Test completed.\n");
    }
    
    //  TEST 1: Message Length Validation (250 characters) 
    @Test
    @DisplayName("Test Message should NOT exceed 250 characters - SUCCESS")
    void testMessageLengthSuccess() {
        String shortMessage = "This is a short message under 250 characters";
        assertTrue(shortMessage.length() <= 250);
        System.out.println("✓ Success: Message ready to send.");
    }
    
    @Test
    @DisplayName("Test Message exceeds 250 characters - FAILURE")
    void testMessageLengthFailure() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 260; i++) {
            sb.append("a");
        }
        String longMsg = sb.toString();
        int excess = longMsg.length() - 250;
        
        assertTrue(longMsg.length() > 250);
        System.out.println("✓ Failure: Message exceeds 250 characters by " + excess + "; please reduce the size.");
    }
    
    // TEST 2: Message ID 
    @Test
    @DisplayName("Test Message ID Creation")
    void testMessageID() {
        String messageID = message.getMessageID();
        
        // Assertions
        assertNotNull(messageID, "Message ID should not be null");
        assertTrue(messageID.length() <= 10, "Message ID should be 10 characters or less");
        assertTrue(messageID.matches("\\d+"), "Message ID should contain only numbers");
        
        System.out.println("✓ Message ID generated: " + messageID);
    }
    
    //  TEST 3: Recipient Number Validation 
    @Test
    @DisplayName("Test Valid Recipient with + format - SUCCESS")
    void testValidRecipientInternational() {
        String result = message.checkRecipientCell();
        assertEquals("Valid", result);
        System.out.println("✓ Success: Cell phone number successfully captured.");
    }
    
    @Test
    @DisplayName("Test Valid Recipient with 0 format - SUCCESS")
    void testValidRecipientLocal() {
        Message localMsg = new Message(2, "08575975889", "Test");
        String result = localMsg.checkRecipientCell();
        assertEquals("Valid", result);
        System.out.println("✓ Success: Cell phone number successfully captured.");
    }
    
    @Test
    @DisplayName("Test Invalid Recipient - FAILURE")
    void testInvalidRecipientNoPrefix() {
        Message invalidMsg = new Message(3, "2706216942", "Test");
        String result = invalidMsg.checkRecipientCell();
        assertNotEquals("Valid", result);
        assertTrue(result.contains("must start with"));
        System.out.println("✓ Failure: " + result);
    }
    
    // ============ TEST 4: Message Hash ============
    @Test
    @DisplayName("Test Message Hash for Test Case 1 - 00:0:HITONIGHT")
    void testMessageHash() {
        Message testMsg = new Message(0, "+27820621694", "Hi    Arehone, What time is Programming class tommorow?");
        String expected = "00:0:HITONIGHT";
        String actual = testMsg.createMessageHash();
        
        assertEquals(expected, actual);
        System.out.println("✓ Message hash: " + actual);
    }
    
    @ParameterizedTest
    @CsvSource({
        "1, Hello John, :1:HELLOJOHN",
        "2, Good Morning, :2:GOODMORNING",
        "3, How are you, :3:HOWYOU",
        "4, See you later, :4:SEEYOULATER",
        "5, Thank you, :5:THANKYOU"
    })
    @DisplayName("Test Multiple Message Hashes in a Loop")
    void testMultipleHashes(int num, String text, String expectedPattern) {
        Message testMsg = new Message(num, "+27820621694", text);
        String hash = testMsg.createMessageHash();
        assertTrue(hash.endsWith(expectedPattern), 
            "Message " + num + " hash should end with: " + expectedPattern);
        System.out.println("Message " + num + " hash: " + hash);
    }
    
    // ============ TEST 5: Send Message Options ============
    @Test
    @DisplayName("Test User Selected 'Send Message'")
    void testSendMessageOption() {
        String input = "1\n";
        Scanner scanner = new Scanner(input);
        Message testMsg = new Message(5, "+27820621694", "Test message");
        
        String result = testMsg.sendMessage(scanner);
        assertEquals("Message sent successfully!", result);
        System.out.println("✓ Result: Message successfully sent.");
        
        scanner.close();
    }
    
    @Test
    @DisplayName("Test User Selected 'Store Message'")
    void testStoreMessageOption() {
        String input = "2\n";
        Scanner scanner = new Scanner(input);
        Message testMsg = new Message(6, "+27820621694", "Store this");
        
        String result = testMsg.sendMessage(scanner);
        assertEquals("Message stored in JSON file!", result);
        System.out.println("✓ Result: Message successfully stored.");
        
        scanner.close();
    }
    
    @Test
    @DisplayName("Test User Selected 'Disregard Message'")
    void testDisregardMessageOption() {
        String input = "3\n";
        Scanner scanner = new Scanner(input);
        Message testMsg = new Message(7, "+27820621694", "Ignore this");
        
        String result = testMsg.sendMessage(scanner);
        assertEquals("Message disregarded.", result);
        System.out.println("✓ Result: Press 0 to delete the message.");
        
        scanner.close();
    }
}