package server;

import common.Message;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * ChatServer - Main server class for the real-time chat application
 * Handles multiple client connections using multithreading
 */
public class ChatServer {
    private static final int PORT = 12345;
    private static final int MAX_CLIENTS = 100;
    
    private ServerSocket serverSocket;
    private ExecutorService threadPool;
    private ConcurrentHashMap<String, User> connectedUsers;
    private CopyOnWriteArrayList<User> userList;
    private boolean isRunning;
    
    public ChatServer() {
        this.threadPool = Executors.newFixedThreadPool(MAX_CLIENTS);
        this.connectedUsers = new ConcurrentHashMap<>();
        this.userList = new CopyOnWriteArrayList<>();
        this.isRunning = false;
    }
    
    /**
     * Start the chat server
     */
    public void start() {
        try {
            serverSocket = new ServerSocket(PORT);
            isRunning = true;
            
            System.out.println("Chat Server started on port " + PORT);
            System.out.println("Waiting for clients to connect...");
            System.out.println("Type 'quit' to stop the server");
            
            // Start server shutdown thread
            Thread shutdownThread = new Thread(this::handleServerShutdown);
            shutdownThread.setDaemon(true);
            shutdownThread.start();
            
            // Main server loop - accept client connections
            while (isRunning) {
                try {
                    Socket clientSocket = serverSocket.accept();
                    System.out.println("New client connected: " + clientSocket.getInetAddress());
                    
                    // Create a new thread to handle this client
                    ClientHandler clientHandler = new ClientHandler(clientSocket, this);
                    threadPool.submit(clientHandler);
                    
                } catch (IOException e) {
                    if (isRunning) {
                        System.err.println("Error accepting client connection: " + e.getMessage());
                    }
                }
            }
            
        } catch (IOException e) {
            System.err.println("Error starting server: " + e.getMessage());
        } finally {
            stop();
        }
    }
    
    /**
     * Stop the chat server
     */
    public void stop() {
        isRunning = false;
        
        // Close all client connections
        for (User user : userList) {
            user.close();
        }
        
        // Shutdown thread pool
        threadPool.shutdown();
        
        // Close server socket
        try {
            if (serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close();
            }
        } catch (IOException e) {
            System.err.println("Error closing server socket: " + e.getMessage());
        }
        
        System.out.println("Chat Server stopped");
    }
    
    /**
     * Add a new user to the server
     */
    public synchronized boolean addUser(User user) {
        String username = user.getUsername();
        
        // Check if username is already taken
        if (connectedUsers.containsKey(username)) {
            return false;
        }
        
        connectedUsers.put(username, user);
        userList.add(user);
        
        System.out.println("User " + username + " added to chat. Total users: " + userList.size());
        // Notify all clients about the updated users list
        broadcastUsersList();
        return true;
    }
    
    /**
     * Remove a user from the server
     */
    public synchronized void removeUser(String username) {
        User user = connectedUsers.remove(username);
        if (user != null) {
            userList.remove(user);
            user.close();
            
            // Notify all users about the user leaving
            broadcastMessage(new Message("SYSTEM", username + " left the chat", Message.MessageType.USER_LEFT));
            // Also broadcast the updated users list
            broadcastUsersList();
            
            System.out.println("User " + username + " removed from chat. Total users: " + userList.size());
        }
    }
    
    /**
     * Broadcast a message to all connected users
     */
    public void broadcastMessage(Message message) {
        String serializedMessage = message.serialize();
        
        for (User user : userList) {
            if (user.isConnected()) {
                try {
                    user.sendMessage(serializedMessage);
                } catch (Exception e) {
                    System.err.println("Error sending message to " + user.getUsername() + ": " + e.getMessage());
                    // Mark user as disconnected if sending fails
                    user.setConnected(false);
                }
            }
        }
        
        // Log the message
        System.out.println(message.toString());
    }
    
    /**
     * Send a message to a specific user
     */
    public void sendPrivateMessage(String recipient, Message message) {
        User user = connectedUsers.get(recipient);
        if (user != null && user.isConnected()) {
            user.sendMessage(message.serialize());
        }
    }
    
    /**
     * Get list of connected usernames
     */
    public String[] getConnectedUsernames() {
        return connectedUsers.keySet().toArray(new String[0]);
    }

    /**
     * Broadcast the current list of connected users to all clients
     */
    public void broadcastUsersList() {
        String[] users = getConnectedUsernames();
        String payload = "USERS: " + String.join(",", users);
        for (User u : userList) {
            if (u.isConnected()) {
                u.sendMessage(payload);
            }
        }
    }
    
    /**
     * Check if a username is available
     */
    public boolean isUsernameAvailable(String username) {
        return !connectedUsers.containsKey(username);
    }
    
    /**
     * Handle server shutdown from console input
     */
    private void handleServerShutdown() {
        try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.InputStreamReader(System.in))) {
            String input;
            while (isRunning && (input = reader.readLine()) != null) {
                if ("quit".equalsIgnoreCase(input.trim())) {
                    System.out.println("Shutting down server...");
                    stop();
                    break;
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading console input: " + e.getMessage());
        }
    }
    
    /**
     * Main method to start the server
     */
    public static void main(String[] args) {
        ChatServer server = new ChatServer();
        
        // Add shutdown hook for graceful shutdown
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\nShutdown signal received...");
            server.stop();
        }));
        
        server.start();
    }
}

