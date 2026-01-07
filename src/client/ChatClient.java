package client;

import common.Message;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * ChatClient - Main client class for the chat application
 * Handles connection to server and message communication
 */
public class ChatClient {
    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 12345;
    
    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;
    private String username;
    private AtomicBoolean isConnected;
    private MessageListener messageListener;
    private ClientGUI gui;
    private boolean isServerMode;
    
    public ChatClient() {
        this.isConnected = new AtomicBoolean(false);
        this.isServerMode = false;
    }
    
    public ChatClient(boolean isServerMode) {
        this.isConnected = new AtomicBoolean(false);
        this.isServerMode = isServerMode;
    }
    
    /**
     * Connect to the chat server
     */
    public boolean connect(String username) {
        try {
            System.out.println("Attempting to connect to server at " + SERVER_HOST + ":" + SERVER_PORT);
            this.username = username;
            socket = new Socket(SERVER_HOST, SERVER_PORT);
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new BufferedReader(new java.io.InputStreamReader(socket.getInputStream()));
            
            System.out.println("Socket connected, sending username: " + username);
            // Send username to server
            out.println(username);
            
            // Read server response
            String response = in.readLine();
            System.out.println("Server response: " + response);
            
            if (response != null && response.startsWith("SUCCESS")) {
                isConnected.set(true);
                
                // Start message listener thread
                messageListener = new MessageListener(this, in);
                Thread listenerThread = new Thread(messageListener);
                listenerThread.setDaemon(true);
                listenerThread.start();
                
                System.out.println("Successfully connected as: " + username);
                return true;
            } else {
                System.err.println("Connection failed: " + response);
                disconnect();
                return false;
            }
            
        } catch (IOException e) {
            System.err.println("Error connecting to server: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Send a message to the server
     */
    public void sendMessage(String message) {
        if (isConnected.get() && out != null) {
            out.println(message);
        }
    }
    
    /**
     * Disconnect from the server
     */
    public void disconnect() {
        isConnected.set(false);
        
        if (messageListener != null) {
            messageListener.stop();
        }
        
        try {
            if (out != null) {
                out.close();
            }
            if (in != null) {
                in.close();
            }
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e) {
            System.err.println("Error closing connection: " + e.getMessage());
        }
        
        if (gui != null) {
            gui.onDisconnected();
        }
    }
    
    /**
     * Handle incoming message from server
     */
    public void handleIncomingMessage(String message) {
        if (gui != null) {
            gui.displayMessage(message);
            gui.playNotificationSound();
        }
    }
    
    /**
     * Handle server response
     */
    public void handleServerResponse(String response) {
        if (response.startsWith("ERROR:")) {
            if (gui != null) {
                gui.showError(response.substring(6).trim());
            }
        } else if (response.startsWith("USERS:")) {
            String users = response.substring(6).trim();
            if (gui != null) {
                gui.updateUserList(users.split(","));
            }
        }
    }
    
    // Getters
    public String getUsername() { return username; }
    public boolean isConnected() { return isConnected.get(); }
    public boolean isServerMode() { return isServerMode; }
    
    /**
     * Set the GUI reference
     */
    public void setGUI(ClientGUI gui) {
        this.gui = gui;
    }
    
    /**
     * Main method to start the client
     */
    public static void main(String[] args) {
        // Check if we should create a server-mode client
        boolean isServerMode = args.length > 0 && "server".equalsIgnoreCase(args[0]);
        
        // Create and show the GUI
        javax.swing.SwingUtilities.invokeLater(() -> {
            ClientGUI gui = new ClientGUI();
            gui.setClient(new ChatClient(isServerMode));
            gui.setVisible(true);
        });
    }
}

