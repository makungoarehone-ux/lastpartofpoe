package com.mycompany.mavenproject2;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Mavenproject2 {

    private static boolean isLoggedIn = false;
    private static Scanner scanner = new Scanner(System.in);
    private static int maxMessages;
    private static int messagesSent = 0;
    
    // Arrays for part 3
    private static List<String> sentMessages = new ArrayList<>();
    private static List<String> disregardedMessages = new ArrayList<>();
    private static List<String> storedMessages = new ArrayList<>();
    private static List<String> messageHashes = new ArrayList<>();
    private static List<String> messageIDs = new ArrayList<>();
    
    //  it Stores full message objects for reference
    private static List<Message> allMessageObjects = new ArrayList<>();

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        // Create your Account
        System.out.print("Enter your firstname: ");
        String firstname = sc.nextLine();

        System.out.print("Enter your lastname: ");
        String lastname = sc.nextLine();
        
        System.out.print("Enter phone number: ");
        String phoneNumber = sc.nextLine();
       
        // Logging into the Account
        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        // Create Login System
        Login login = new Login(username, password, phoneNumber);

        String registrationStatus = login.registerUser();
        System.out.println(registrationStatus);

        if (registrationStatus.equals("Username and password registered successfully")) {

            System.out.print("Enter username for login: ");
            String enteredUsername = sc.nextLine();

            System.out.print("Enter password for login: ");
            String enteredPassword = sc.nextLine();

            boolean loginSuccessful = login.loginUser(
                    enteredUsername, enteredPassword, firstname, lastname
            );

            System.out.println(login.returnLoginStatus(loginSuccessful));
            
            // If login successful, proceed to QuickChat
            if (loginSuccessful) {
                System.out.println(" Redirecting to QuickChat");
                runQuickChat();
            }
        }
    }
    
    // QuickChat 
    private static void runQuickChat() {
        System.out.println("Welcome to QuickChat.");
        
        // Login for QuickChat
        if (!quickChatLogin()) {
            System.out.println("Login failed. Exiting application.");
            return;
        }
        
        // Get number of messages user wants to enter
        System.out.print("How many messages do you wish to enter? ");
        maxMessages = scanner.nextInt();
        scanner.nextLine();
        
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
                    System.out.println(Message.printMessages());
                    break;
                case 3:
                    storedMessagesMenu();
                    break;
                case 4:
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
    }
    
    private static boolean quickChatLogin() {
        System.out.println("Please login to QuickChat.");
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        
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
        System.out.println("-------- + QuickChat Menu ------");
        System.out.println("1. Send Messages");
        System.out.println("2. Show recently sent messages");
        System.out.println("3. Stored Messages");
        System.out.println("4. Quit");
        System.out.print("Choose an option: ");
    }
    
    private static void storedMessagesMenu() {
        System.out.println("--------Stored Messages Menu --------");
        System.out.println("1. Display the sender and recipient of all stored messages");
        System.out.println("2. Display the longest stored message");
        System.out.println("3. Search for a message ID and display the corresponding recipient and message");
        System.out.println("4. Search for all the messages stored for a particular recipient");
        System.out.println("5. Delete a message using the message hash");
        System.out.println("6. Display a report that lists the full details of all the stored messages");
        System.out.println("7. Return to main menu");
        System.out.print("Choose an option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch(choice) {
            case 1:
                displaySenderAndRecipient();
                break;
            case 2:
                displayLongestMessage();
                break;
            case 3:
                searchByMessageID();
                break;
            case 4:
                searchByRecipient();
                break;
            case 5:
                deleteByMessageHash();
                break;
            case 6:
                displayFullReport();
                break;
            case 7:
                return;
            default:
                System.out.println("Invalid option.");
        }
    }
    
    // 2a: Display the sender and recipient of all stored messages
    private static void displaySenderAndRecipient() {
        System.out.println("------Sender and Recipient of All Stored Messages -----");
        if (allMessageObjects.isEmpty()) {
            System.out.println("No stored messages found.");
            return;
        }
        
        for (Message msg : allMessageObjects) {
            System.out.println("Sender: " + (msg.getSender() != null ? msg.getSender() : "User"));
            System.out.println("Recipient: " + msg.getRecipient());
            System.out.println("*********************************");
        }
    }
    
    // 2b: Display the longest stored message
    private static void displayLongestMessage() {
        System.out.println("---------- Longest Stored Message ----------");
        if (allMessageObjects.isEmpty()) {
            System.out.println("No stored messages found.");
            return;
        }
        
        Message longestMessage = null;
        int maxLength = 0;
        
        for (Message msg : allMessageObjects) {
            if (msg.getMessageText().length() > maxLength) {
                maxLength = msg.getMessageText().length();
                longestMessage = msg;
            }
        }
        
        if (longestMessage != null) {
            System.out.println("Message: " + longestMessage.getMessageText());
            System.out.println("Length: " + maxLength + " characters");
            System.out.println("Recipient: " + longestMessage.getRecipient());
        }
    }
    
    // 2c: Search for a message ID and display the corresponding recipient and message
    private static void searchByMessageID() {
        System.out.print("\nEnter Message ID to search: ");
        String searchID = scanner.nextLine();
        
        boolean found = false;
        for (Message msg : allMessageObjects) {
            if (msg.getMessageID().equals(searchID)) {
                System.out.println("------------ Message Found ---------------");
                System.out.println("Recipient: " + msg.getRecipient());
                System.out.println("Message: " + msg.getMessageText());
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("No message found with ID: " + searchID);
        }
    }
    
    // 2d: Search for all the messages stored for a particular recipient
    private static void searchByRecipient() {
        System.out.print("\nEnter recipient number to search: ");
        String searchRecipient = scanner.nextLine();
        
        List<Message> foundMessages = new ArrayList<>();
        for (Message msg : allMessageObjects) {
            if (msg.getRecipient().equals(searchRecipient)) {
                foundMessages.add(msg);
            }
        }
        
        if (foundMessages.isEmpty()) {
            System.out.println("No messages found for recipient: " + searchRecipient);
        } else {
            System.out.println("-------------Messages for " + searchRecipient + " ----------");
            for (Message msg : foundMessages) {
                System.out.println("Message: " + msg.getMessageText());
                System.out.println("************************************");
            }
        }
    }
    
    // 2e: Delete a message using the message hash
    private static void deleteByMessageHash() {
        System.out.print("\nEnter Message Hash to delete: ");
        String hashToDelete = scanner.nextLine();
        
        boolean found = false;
        for (int i = 0; i < allMessageObjects.size(); i++) {
            if (allMessageObjects.get(i).getMessageHash().equals(hashToDelete)) {
                System.out.println("Message: \"" + allMessageObjects.get(i).getMessageText() + "\" successfully deleted.");
                allMessageObjects.remove(i);
                // Also remove from tracking arrays if they exist
                if (i < sentMessages.size()) sentMessages.remove(i);
                if (i < messageHashes.size()) messageHashes.remove(i);
                if (i < messageIDs.size()) messageIDs.remove(i);
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("No message found with hash: " + hashToDelete);
        }
    }
    
    // 2f: Display a report that lists the full details of all the stored messages
    private static void displayFullReport() {
        System.out.println("--------------------- FULL STORED MESSAGES REPORT --------------");
        if (allMessageObjects.isEmpty()) {
            System.out.println("No stored messages found.");
            return;
        }
        
        System.out.println("Total Messages: " + allMessageObjects.size());
        System.out.println("***********************************************");
        
        for (Message msg : allMessageObjects) {
            System.out.println("Message Hash: " + msg.getMessageHash());
            System.out.println("Message ID: " + msg.getMessageID());
            System.out.println("Recipient: " + msg.getRecipient());
            System.out.println("Message: " + msg.getMessageText());
            System.out.println("-------------------------------------");
        }
    }
    
    private static void sendMessage() {
        if (!isLoggedIn) {
            System.out.println("Please login first to send messages.");
            return;
        }
        
        System.out.println("\n--- Send a New Message ---");
        
        // Get recipient with clear instructions
        System.out.println("Recipient format options:");
        System.out.println("  • International: +27 (max 10 chars total)");
        System.out.println("  • Local: 0 (max 10 chars total)");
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
        System.out.println("\n--- Send Message Options ---");
        System.out.println("1. Send Message");
        System.out.println("2. Store Message in file");
        System.out.println("3. Disregard Message");
        System.out.print("Choose an option (1-3): ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch(choice) {
            case 1:
                message.setSender("User");
                sentMessages.add(message.getMessageText());
                messageHashes.add(message.getMessageHash());
                messageIDs.add(message.getMessageID());
                allMessageObjects.add(message);
                message.displayMessageDetails();
                message.storeMessage();
                System.out.println("Message sent successfully!");
                break;
            case 2:
                storedMessages.add(message.getMessageText());
                messageHashes.add(message.getMessageHash());
                messageIDs.add(message.getMessageID());
                allMessageObjects.add(message);
                message.storeMessage();
                System.out.println("Message stored in file!");
                break;
            case 3:
                disregardedMessages.add(message.getMessageText());
                System.out.println("Message disregarded.");
                break;
            default:
                System.out.println("Invalid option. Message not processed.");
        }
    }
}

// Separate Login class
class Login {

    private String username;
    private String password;
    private String phoneNumber;

    public Login(String username, String password, String phoneNumber) {
        this.username = username;
        this.password = password;
        this.phoneNumber = phoneNumber;
    }

    public boolean checkUserName() {
        if (username.length() > 5 || !username.contains("_")) {
            System.out.println("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than 5 characters in length.");
            return false;
        }
        System.out.println("Username successfully captured");
        return true;
    }

    public boolean checkPasswordComplexity() {
        if (password.length() < 8 ||
            !password.matches(".*[A-Z].*") ||
            !password.matches(".*\\d.*") ||
            !password.matches(".*[^a-zA-Z0-9].*")) {

            System.out.println("Password is not correctly formatted, please ensure that the password contains at least 8 characters, a capital letter, a number and a special character.");
            return false;
        }

        System.out.println("Password successfully captured");
        return true;
    }

    public boolean checkPhoneNumber() {
        if (phoneNumber.startsWith("+27")) {
            String rest = phoneNumber.substring(3);
            if (rest.matches("\\d{9}")) {
                System.out.println("Phone number successfully captured");
                return true;
            }
        } 
        else if (phoneNumber.startsWith("0")) {
            if (phoneNumber.matches("0\\d{9}")) {
                System.out.println("Phone number successfully captured");
                return true;
            }
        }

        System.out.println("Phone number is not correctly formatted. It must start with +27 or 0 and be valid.");
        return false;
    }

    public String registerUser() {
        if (!checkUserName() || !checkPasswordComplexity() || !checkPhoneNumber()) {
            return "Registration unsuccessful";
        } else {
            return "Username and password registered successfully";
        }
    }

    public boolean loginUser(String enteredUsername, String enteredPassword,
                             String firstname, String lastname) {

        if (enteredUsername.equals(username) && enteredPassword.equals(password)) {
            System.out.println("Welcome, " + firstname + " " + lastname + ", it is great to see you again.");
            return true;
        } else {
            System.out.println("Username or password is incorrect, please try again.");
            return false;
        }
    }

    public String returnLoginStatus(boolean isSuccessful) {
        if (isSuccessful) {
            return "Login successful";
        } else {
            return "Login unsuccessful. Username or password is incorrect";
        }
    }
}

// Message class
class Message {
    private String messageID;
    private int messageNumber;
    private String recipient;
    private String messageText;
    private String messageHash;
    private String sender;
    private static int totalMessagesSent = 0;
    private static List<Message> allMessages = new ArrayList<>();
    private static Random random = new Random();

    // Constructor
    public Message(int messageNumber, String recipient, String messageText) {
        this.messageNumber = messageNumber;
        this.recipient = recipient;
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

    // Method 2: Check recipient cell number
    public String checkRecipientCell() {
        if (recipient.length() > 10) {
            return "Error: Recipient number exceeds 10 characters";
        }
        if (!recipient.startsWith("+") && !recipient.startsWith("0")) {
            return "Error: Recipient number must start with an international code (+) or 0 for local numbers";
        }
        return "Valid";
    }

    // Method 3: Create message hash
    public String createMessageHash() {
        String[] words = messageText.trim().split("\\s+");
        String firstWord = words.length > 0 ? words[0] : "";
        String lastWord = words.length > 1 ? words[words.length - 1] : firstWord;
        
        if (firstWord.isEmpty()) {
            return messageID.substring(0, 2) + ":" + messageNumber + ":EMPTY";
        }
        
        String hash = messageID.substring(0, 2) + ":" + messageNumber + ":" + firstWord + lastWord;
        return hash.toUpperCase();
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

    // Getters and Setters
    public String getMessageID() { return messageID; }
    public String getMessageHash() { return messageHash; }
    public String getRecipient() { return recipient; }
    public String getMessageText() { return messageText; }
    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }
}