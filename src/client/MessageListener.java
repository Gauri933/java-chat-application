package client;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import common.Message;

/**
 * MessageListener - Handles incoming messages from the server
 * Runs in a separate thread to listen for server messages
 */
public class MessageListener implements Runnable {
    private ChatClient client;
    private BufferedReader in;
    private AtomicBoolean isRunning;
    
    public MessageListener(ChatClient client, BufferedReader in) {
        this.client = client;
        this.in = in;
        this.isRunning = new AtomicBoolean(true);
    }
    
    @Override
    public void run() {
        try {
            String message;
            while (isRunning.get() && (message = in.readLine()) != null) {
                System.out.println("DEBUG: Received message: " + message);
                
                if (message.startsWith("ERROR:") || message.startsWith("SUCCESS:") || message.startsWith("USERS:")) {
                    // Handle server responses
                    System.out.println("DEBUG: Handling server response: " + message);
                    client.handleServerResponse(message);
                } else {
                    // Handle regular messages - try to deserialize first
                    System.out.println("DEBUG: Handling regular message: " + message);
                    try {
                        Message chatMessage = Message.deserialize(message);
                        System.out.println("DEBUG: Deserialized message: " + chatMessage.toString());
                        client.handleIncomingMessage(chatMessage.toString());
                    } catch (Exception e) {
                        System.out.println("DEBUG: Deserialization failed: " + e.getMessage());
                        // If deserialization fails, check if it's a system message
                        if (message.contains("|") && message.contains("SYSTEM")) {
                            // This is a system message, format it nicely
                            String[] parts = message.split("\\|");
                            if (parts.length >= 3) {
                                String formattedMessage = String.format("⚙️ %s: %s", parts[0], parts[1]);
                                System.out.println("DEBUG: Formatted system message: " + formattedMessage);
                                client.handleIncomingMessage(formattedMessage);
                            } else {
                                client.handleIncomingMessage(message);
                            }
                        } else {
                            // Regular message, display as is
                            System.out.println("DEBUG: Displaying raw message: " + message);
                            client.handleIncomingMessage(message);
                        }
                    }
                }
            }
        } catch (IOException e) {
            if (isRunning.get()) {
                System.err.println("Error reading from server: " + e.getMessage());
            }
        } finally {
            // Connection lost
            if (isRunning.get()) {
                client.disconnect();
            }
        }
    }
    
    /**
     * Stop the message listener
     */
    public void stop() {
        isRunning.set(false);
    }
}
