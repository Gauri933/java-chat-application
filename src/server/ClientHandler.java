package server;

import common.Message;
import java.io.BufferedReader;
import java.io.IOException;
import java.net.Socket;

/**
 * ClientHandler - Handles individual client connections
 * Runs in a separate thread for each connected client
 */
public class ClientHandler implements Runnable {
    private Socket clientSocket;
    private ChatServer server;
    private User user;
    private BufferedReader in;
    private boolean isRunning;
    
    public ClientHandler(Socket clientSocket, ChatServer server) {
        this.clientSocket = clientSocket;
        this.server = server;
        this.isRunning = true;
    }
    
    @Override
    public void run() {
        try {
            in = new BufferedReader(new java.io.InputStreamReader(clientSocket.getInputStream()));
            
            // First message should be the username
            String username = in.readLine();
            if (username == null || username.trim().isEmpty()) {
                System.err.println("Invalid username received from client");
                return;
            }
            
            username = username.trim();
            
            // Create user object
            user = new User(username, clientSocket);
            
            // Try to add user to server
            if (!server.addUser(user)) {
                // Username already taken
                user.sendMessage("ERROR: Username '" + username + "' is already taken. Please choose another.");
                user.close();
                return;
            }
            
            // Send welcome message
            user.sendMessage("SUCCESS: Connected to chat server as '" + username + "'");
            
            // Send list of connected users
            String[] connectedUsers = server.getConnectedUsernames();
            if (connectedUsers.length > 1) {
                user.sendMessage("USERS: " + String.join(",", connectedUsers));
            }
            
            // Now broadcast the join message to all users (including this one)
            server.broadcastMessage(new Message("SYSTEM", username + " joined the chat", Message.MessageType.USER_JOINED));
            
            // Main message handling loop
            String message;
            while (isRunning && (message = in.readLine()) != null) {
                handleMessage(message);
            }
            
        } catch (IOException e) {
            System.err.println("Error handling client " + (user != null ? user.getUsername() : "unknown") + ": " + e.getMessage());
        } finally {
            cleanup();
        }
    }
    
    /**
     * Handle incoming messages from the client
     */
    private void handleMessage(String message) {
        if (message == null || message.trim().isEmpty()) {
            return;
        }
        
        message = message.trim();
        
        // Handle different message types
        if (message.startsWith("/")) {
            handleCommand(message);
        } else {
            handleChatMessage(message);
        }
    }
    
    /**
     * Handle chat commands
     */
    private void handleCommand(String command) {
        String[] parts = command.split(" ", 2);
        String cmd = parts[0].toLowerCase();
        
        switch (cmd) {
            case "/quit":
            case "/exit":
                isRunning = false;
                break;
                
            case "/users":
                String[] users = server.getConnectedUsernames();
                user.sendMessage("Connected users: " + String.join(", ", users));
                break;
                
            case "/help":
                user.sendMessage("Available commands: /quit, /exit, /users, /help, /pm <username> <message>");
                break;
                
            case "/pm":
                if (parts.length >= 2) {
                    String[] pmParts = parts[1].split(" ", 2);
                    if (pmParts.length >= 2) {
                        String recipient = pmParts[0];
                        String pmMessage = pmParts[1];
                        Message privateMessage = new Message(user.getUsername(), pmMessage, Message.MessageType.CHAT);
                        server.sendPrivateMessage(recipient, privateMessage);
                        user.sendMessage("PM to " + recipient + ": " + pmMessage);
                    } else {
                        user.sendMessage("Usage: /pm <username> <message>");
                    }
                } else {
                    user.sendMessage("Usage: /pm <username> <message>");
                }
                break;
                
            default:
                user.sendMessage("Unknown command: " + cmd + ". Type /help for available commands.");
                break;
        }
    }
    
    /**
     * Handle regular chat messages
     */
    private void handleChatMessage(String message) {
        Message chatMessage = new Message(user.getUsername(), message, Message.MessageType.CHAT);
        server.broadcastMessage(chatMessage);
    }
    
    /**
     * Clean up resources when client disconnects
     */
    private void cleanup() {
        isRunning = false;
        
        if (user != null) {
            server.removeUser(user.getUsername());
        }
        
        try {
            if (in != null) {
                in.close();
            }
            if (clientSocket != null && !clientSocket.isClosed()) {
                clientSocket.close();
            }
        } catch (IOException e) {
            System.err.println("Error closing client connection: " + e.getMessage());
        }
        
        System.out.println("Client handler cleanup completed for " + (user != null ? user.getUsername() : "unknown"));
    }
    
    /**
     * Stop the client handler
     */
    public void stop() {
        isRunning = false;
    }
}

