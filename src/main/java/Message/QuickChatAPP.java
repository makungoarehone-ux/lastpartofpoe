

package Message;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Random;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

class Message {
    private String messageID;
    private int messageNumber;
    private String recipient;
    private String messageText;
    private String messageHash;
    private static int totalMessagesSent = 0;
    private static List<Message> allMessages = new ArrayList<>();
    private static Random random = new Random();

    // Constructor
   public Message(int messageNumber, String recipient, String messageText) {
    this.messageNumber = messageNumber;
    this.recipient = recipient.trim();  // ← ADD .trim() HERE
    this.messageText = messageText;
    this.messageID = generateMessageID();
    this.messageHash = createMessageHash();
}
    // Generate random 10-digit message ID
    private String generateMessageID() {
        long id = 1000000000L + (long)(random.nextDouble() * 9000000000L);
        return String.valueOf(id);
    }

    // Method 1: Check if message ID is not more than 10 characters
    public boolean checkMessageID() {
        return messageID.length() <= 10;
    }

    // Method 2: Check recipient cell number - allows +27 or 0 format
   public String checkRecipientCell() {
    String cleanRecipient = recipient.trim();  // ← ADD THIS LINE
    if (cleanRecipient.length() > 10) {
        return "Error: Recipient number exceeds 10 characters";
    }
    if (!cleanRecipient.startsWith("+") && !cleanRecipient.startsWith("0")) {
        return "Error: Recipient number must start with an international code (+) or 0 for local numbers";
    }
    return "Valid";
}

    // Method 3: Create message hash
    public String createMessageHash() {
        String[] words = messageText.trim().split("\\s+");
        String firstWord = words.length > 0 ? words[0] : "";
        String lastWord = words.length > 1 ? words[words.length - 1] : firstWord;
        
        // Handle empty message
        if (firstWord.isEmpty()) {
            return messageID.substring(0, 2) + ":" + messageNumber + ":EMPTY";
        }
        
        String hash = messageID.substring(0, 2) + ":" + messageNumber + ":" + firstWord + lastWord;
        return hash.toUpperCase();
    }

    // Method 4: Send message options
    public String sendMessage(Scanner scanner) {
        System.out.println("\n--- Send Message Options ---");
        System.out.println("1. Send Message");
        System.out.println("2. Store Message in JSON file");
        System.out.println("3. Disregard Message");
        System.out.print("Choose an option (1-3): ");
        
        int choice = scanner.nextInt();
        scanner.nextLine(); 
        
        switch(choice) {
            case 1:
                totalMessagesSent++;
                allMessages.add(this);
                displayMessageDetails();
                storeMessage();
                return "Message sent successfully!";
            case 2:
                storeMessage();
                return "Message stored in JSON file!";
            case 3:
                return "Message disregarded.";
            default:
                return "Invalid option. Message not processed.";
        }
    }

    // Display message details
    public void displayMessageDetails() {
        System.out.println("\n=== Message Details ===");
        System.out.println("Message ID: " + messageID);
        System.out.println("Message Hash: " + messageHash);
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + messageText);
        System.out.println("======================\n");
    }

    // Store message in file
    public void storeMessage() {
        try (FileWriter file = new FileWriter("messages.txt", true)) {
            file.write("=== Message " + messageNumber + " ===\n");
            file.write("Message ID: " + messageID + "\n");
            file.write("Message Hash: " + messageHash + "\n");
            file.write("Recipient: " + recipient + "\n");
            file.write("Message: " + messageText + "\n");
            file.write("Timestamp: " + java.time.LocalDateTime.now() + "\n");
            file.write("------------------------\n");
            System.out.println("Message stored in messages.txt");
        } catch (IOException e) {
            System.out.println("Error storing message: " + e.getMessage());
        }
    }

    // Print all messages
    public static String printMessages() {
        if (allMessages.isEmpty()) {
            return "No messages have been sent yet.";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("\n=== All Sent Messages ===\n");
        for (Message msg : allMessages) {
            sb.append("Message ID: ").append(msg.messageID).append("\n");
            sb.append("Message Hash: ").append(msg.messageHash).append("\n");
            sb.append("Recipient: ").append(msg.recipient).append("\n");
            sb.append("Message: ").append(msg.messageText).append("\n");
            sb.append("------------------------\n");
        }
        return sb.toString();
    }

    // Return total number of messages sent
    public static int returnTotalMessages() {
        return totalMessagesSent;
    }

    // Getters
    public String getMessageID() { return messageID; }
    public String getMessageHash() { return messageHash; }
    public String getRecipient() { return recipient; }
    public String getMessageText() { return messageText; }
}


public class QuickChatAPP {
    private static boolean isLoggedIn = false;
    private static Scanner scanner = new Scanner(System.in);
    private static int maxMessages;
    private static int messagesSent = 0;

    public static void main(String[] args) {
        System.out.println("Welcome to QuickChat.");
        
        // Login process
        if (!login()) {
            System.out.println("Login failed. Exiting application.");
            return;
        }
        
        // Get number of messages user wants to enter
        System.out.print("How many messages do you wish to enter? ");
        maxMessages = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        boolean running = true;
        
        while (running && messagesSent < maxMessages) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();  
            
            switch(choice) {
                case 1:
                    sendMessage();
                    break;
                case 2:
                    System.out.println("Coming Soon.");
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        
        if (messagesSent >= maxMessages && messagesSent > 0) {
            System.out.println("\nYou have reached the maximum number of messages (" + maxMessages + ").");
            System.out.println("Total messages sent: " + Message.returnTotalMessages());
            System.out.println(Message.printMessages());
        } else if (messagesSent >= maxMessages) {
            System.out.println("\nYou have reached the maximum number of messages (" + maxMessages + ").");
        }
        
        scanner.close();
    }
    
    private static boolean login() {
        System.out.println("Please login to continue.");
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        
        // Updated authentication - accepts your credentials
        if (username.equals("Are_") && password.equals("Arehone@2007")) {
            isLoggedIn = true;
            System.out.println("Login successful!\n");
            return true;
        } else {
            System.out.println("Invalid credentials.");
            return false;
        }
    }
    
    private static void displayMenu() {
        System.out.println("\n=== QuickChat Menu ===");
        System.out.println("1. Send Messages");
        System.out.println("2. Show recently sent messages");
        System.out.println("3. Quit");
        System.out.print("Choose an option: ");
    }
    
    private static void sendMessage() {
        if (!isLoggedIn) {
            System.out.println("Please login first to send messages.");
            return;
        }
        
        System.out.println("\n--- Send a New Message ---");
        
        // Get recipient with clear instructions
        System.out.println("Recipient format options:");
        System.out.println("  • International: +27XXXXXXXX (max 10 chars total)");
        System.out.println("  • Local: 0XXXXXXXX (max 10 chars total)");
        System.out.print("Enter recipient cell number: ");
        String recipient = scanner.nextLine();
        
        // Validate length
        if (recipient.length() > 10) {
            System.out.println("Error: Recipient number exceeds 10 characters");
            return;
        }
        
        // Get message
        System.out.print("Enter your message (max 250 characters): ");
        String messageText = scanner.nextLine();
        
        // Check message length
        if (messageText.length() > 250) {
            System.out.println("Please enter a message of less than 250 characters.");
            return;
        }
        
        // Create message object
        messagesSent++;
        Message message = new Message(messagesSent, recipient, messageText);
        
        // Validate message ID
        if (!message.checkMessageID()) {
            System.out.println("Error: Message ID generation failed");
            return;
        }
        
        // Validate recipient
        String recipientValidation = message.checkRecipientCell();
        if (!recipientValidation.equals("Valid")) {
            System.out.println(recipientValidation);
            return;
        }
        
        System.out.println("Message validated!");
        
        // Send message with options
        String result = message.sendMessage(scanner);
        System.out.println(result);
    }
}
