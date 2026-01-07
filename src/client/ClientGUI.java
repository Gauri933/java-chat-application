package client;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Modern ClientGUI - Enhanced Swing GUI for the chat client
 * Features modern UI/UX design with better styling and user experience
 */
public class ClientGUI extends JFrame {
    private ChatClient client;
    private JTextArea chatArea;
    private JTextField messageField;
    private JButton sendButton;
    private JButton connectButton;
    private JButton disconnectButton;
    private JButton soundButton;
    private JTextField usernameField;
    private JList<String> userList;
    private DefaultListModel<String> userListModel;
    private JLabel statusLabel;
    private JLabel titleLabel;
    private JPanel mainPanel;
    private JPanel chatPanel;
    private JPanel userPanel;
    private JPanel inputPanel;
    private JPanel connectionPanel;
    
    // Modern color scheme
    private Color primaryColor = new Color(41, 128, 185);
    private Color secondaryColor = new Color(52, 152, 219);
    private Color backgroundColor = new Color(236, 240, 241);
    private Color textColor = new Color(44, 62, 80);
    private Color successColor = new Color(39, 174, 96);
    private Color errorColor = new Color(231, 76, 60);
    private Color lightGray = new Color(245, 245, 245);
    private Color darkGray = new Color(52, 73, 94);
    private boolean soundEnabled = true;
    
    public ClientGUI() {
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        applyModernStyling();
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Client");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setResizable(true);
        setVisible(true);
        setAlwaysOnTop(false);
        
        updateConnectionStatus(false);
    }
    
    /**
     * Initialize GUI components with modern styling
     */
    private void initializeComponents() {
        // Title label - cleaner design
        titleLabel = new JLabel("Client", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBackground(darkGray);
        titleLabel.setOpaque(true);
        
        // Chat area with modern styling
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        chatArea.setBackground(Color.WHITE);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setMargin(new Insets(10, 15, 10, 15));
        
        // Message input with modern styling
        messageField = new JTextField();
        messageField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        messageField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        
        // Modern buttons
        sendButton = createModernButton("📤 Send", primaryColor);
        connectButton = createModernButton("🔗 Connect", successColor);
        disconnectButton = createModernButton("❌ Disconnect", errorColor);
        soundButton = createModernButton("🔊 Sound", secondaryColor);
        
        // Username input
        usernameField = new JTextField();
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        usernameField.setText("User" + (int)(Math.random() * 1000));
        usernameField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        
        // User list with modern styling
        userListModel = new DefaultListModel<>();
        userList = new JList<>(userListModel);
        userList.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        userList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        userList.setBackground(lightGray);
        userList.setCellRenderer(new ModernListCellRenderer());
        
        // Status label with cleaner styling
        statusLabel = new JLabel("Disconnected");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusLabel.setForeground(Color.GRAY);
        
        // Create panels
        mainPanel = new JPanel(new BorderLayout());
        chatPanel = new JPanel(new BorderLayout());
        userPanel = new JPanel(new BorderLayout());
        inputPanel = new JPanel(new BorderLayout());
        connectionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    }
    
    /**
     * Create a modern styled button
     */
    private JButton createModernButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Add hover effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.darker());
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
    
    /**
     * Setup the modern layout
     */
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Top panel - Title and connection controls
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(darkGray);
        topPanel.setBorder(new EmptyBorder(15, 20, 15, 20));
        
        topPanel.add(titleLabel, BorderLayout.NORTH);
        
        // Connection controls
        connectionPanel.setBackground(darkGray);
        connectionPanel.setBorder(new EmptyBorder(10, 0, 0, 0));
        
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setForeground(Color.WHITE);
        connectionPanel.add(usernameLabel);
        connectionPanel.add(usernameField);
        connectionPanel.add(Box.createHorizontalStrut(10));
        connectionPanel.add(connectButton);
        connectionPanel.add(Box.createHorizontalStrut(5));
        connectionPanel.add(disconnectButton);
        connectionPanel.add(Box.createHorizontalStrut(10));
        connectionPanel.add(soundButton);
        connectionPanel.add(Box.createHorizontalStrut(20));
        connectionPanel.add(statusLabel);
        
        topPanel.add(connectionPanel, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);
        
        // Center panel - Chat area and user list
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(backgroundColor);
        centerPanel.setBorder(new EmptyBorder(10, 20, 10, 20));
        
        // Chat area with scroll - cleaner design
        JScrollPane chatScroll = new JScrollPane(chatArea);
        chatScroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        chatScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        chatScroll.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        chatScroll.setPreferredSize(new Dimension(700, 400));
        
        // User list with scroll - cleaner design
        JScrollPane userScroll = new JScrollPane(userList);
        userScroll.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        userScroll.setPreferredSize(new Dimension(200, 400));
        
        centerPanel.add(chatScroll, BorderLayout.CENTER);
        centerPanel.add(userScroll, BorderLayout.EAST);
        add(centerPanel, BorderLayout.CENTER);
        
        // Bottom panel - Message input
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(backgroundColor);
        bottomPanel.setBorder(new EmptyBorder(10, 20, 20, 20));
        
        inputPanel.setBackground(backgroundColor);
        inputPanel.add(messageField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        
        bottomPanel.add(inputPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }
    
    /**
     * Apply modern styling to components
     */
    private void applyModernStyling() {
        // Use default look and feel
        
        // Set background color
        getContentPane().setBackground(backgroundColor);
        
        // Custom scrollbar styling
        UIManager.put("ScrollBar.thumb", primaryColor);
        UIManager.put("ScrollBar.track", lightGray);
    }
    
    /**
     * Setup event handlers
     */
    private void setupEventHandlers() {
        // Connect button
        connectButton.addActionListener(e -> connectToServer());
        
        // Disconnect button
        disconnectButton.addActionListener(e -> disconnectFromServer());
        
        // Sound button
        soundButton.addActionListener(e -> toggleSound());
        
        // Send button
        sendButton.addActionListener(e -> sendMessage());
        
        // Message field - Enter key to send
        messageField.addActionListener(e -> sendMessage());
        
        // Window close event
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                disconnectFromServer();
                System.exit(0);
            }
        });
    }
    
    /**
     * Connect to the server
     */
    private void connectToServer() {
        String username = usernameField.getText().trim();
        if (username.isEmpty()) {
            showError("Please enter a username");
            return;
        }
        
        if (username.length() > 20) {
            showError("Username must be 20 characters or less");
            return;
        }
        
        connectButton.setEnabled(false);
        usernameField.setEnabled(false);
        connectButton.setText("🔄 Connecting...");
        
        // Try to connect in a separate thread to avoid blocking UI
        SwingWorker<Boolean, Void> connectWorker = new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                return client.connect(username);
            }
            
            @Override
            protected void done() {
                try {
                    boolean connected = get();
                    if (connected) {
                        updateConnectionStatus(true);
                        addChatMessage("System", "✅ Connected to server as: " + username, "system");
                        messageField.requestFocus();
                    } else {
                        updateConnectionStatus(false);
                        connectButton.setEnabled(true);
                        usernameField.setEnabled(true);
                        connectButton.setText("🔗 Connect");
                        showError("Failed to connect to server. Make sure server is running!");
                    }
                } catch (Exception e) {
                    updateConnectionStatus(false);
                    connectButton.setEnabled(true);
                    usernameField.setEnabled(true);
                    connectButton.setText("🔗 Connect");
                    showError("Connection error: " + e.getMessage());
                }
            }
        };
        connectWorker.execute();
    }
    
    /**
     * Disconnect from the server
     */
    private void disconnectFromServer() {
        client.disconnect();
        updateConnectionStatus(false);
        addChatMessage("System", "❌ Disconnected from server", "system");
    }
    
    /**
     * Send a message
     */
    private void sendMessage() {
        String message = messageField.getText().trim();
        if (!message.isEmpty() && client.isConnected()) {
            client.sendMessage(message);
            addChatMessage(client.getUsername(), message, "own");
            messageField.setText("");
        }
    }
    
    /**
     * Add a message to the chat area with enhanced formatting
     */
    private void addChatMessage(String sender, String message, String type) {
        SwingUtilities.invokeLater(() -> {
            String timestamp = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
            String formattedMessage;
            
            switch (type) {
                case "own":
                    formattedMessage = String.format("ME(%s) - %s", sender, message);
                    break;
                case "system":
                    formattedMessage = String.format("⚙️ %s: %s", sender, message);
                    break;
                default:
                    formattedMessage = String.format("%s(decrypt) - %s", sender, message);
                    break;
            }
            
            chatArea.append(formattedMessage + "\n");
            chatArea.setCaretPosition(chatArea.getDocument().getLength());
        });
    }
    
    /**
     * Display a message in the chat area with enhanced formatting
     */
    public void displayMessage(String message) {
        System.out.println("DEBUG GUI: Displaying message: " + message);
        SwingUtilities.invokeLater(() -> {
            // Parse the message to extract sender and content
            // Message format: [timestamp] Username: message
            if (message.contains(": ")) {
                String[] parts = message.split(": ", 2);
                if (parts.length == 2) {
                    String senderPart = parts[0].trim();
                    String content = parts[1];
                    
                    // Extract username from "[timestamp] Username" format
                    String sender = senderPart;
                    if (senderPart.contains("] ")) {
                        sender = senderPart.substring(senderPart.lastIndexOf("] ") + 2).trim();
                    }
                    
                    // Check if it's a system message
                    if (sender.equals("SYSTEM")) {
                        chatArea.append("⚙️ " + content + "\n");
                    } else {
                        // Regular message from another user
                        chatArea.append(sender + " - " + content + "\n");
                    }
                } else {
                    chatArea.append(message + "\n");
                }
            } else {
                chatArea.append(message + "\n");
            }
            
            chatArea.setCaretPosition(chatArea.getDocument().getLength());
        });
    }
    
    /**
     * Update the user list
     */
    public void updateUserList(String[] users) {
        SwingUtilities.invokeLater(() -> {
            userListModel.clear();
            for (String user : users) {
                if (!user.isEmpty()) {
                    userListModel.addElement("👤 " + user);
                }
            }
        });
    }
    
    /**
     * Show an error message with modern styling
     */
    public void showError(String error) {
        SwingUtilities.invokeLater(() -> {
            JOptionPane.showMessageDialog(this, 
                "❌ " + error, 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        });
    }
    
    /**
     * Update connection status with cleaner styling
     */
    private void updateConnectionStatus(boolean connected) {
        SwingUtilities.invokeLater(() -> {
            if (connected) {
                statusLabel.setText("Connected to: localhost");
                statusLabel.setForeground(Color.WHITE);
                connectButton.setEnabled(false);
                connectButton.setText("🔗 Connect");
                disconnectButton.setEnabled(true);
                usernameField.setEnabled(false);
                messageField.setEnabled(true);
                sendButton.setEnabled(true);
            } else {
                statusLabel.setText("Disconnected");
                statusLabel.setForeground(Color.GRAY);
                connectButton.setEnabled(true);
                disconnectButton.setEnabled(false);
                usernameField.setEnabled(true);
                messageField.setEnabled(false);
                sendButton.setEnabled(false);
                userListModel.clear();
            }
        });
    }
    
    /**
     * Set the client reference
     */
    public void setClient(ChatClient client) {
        this.client = client;
        client.setGUI(this);
        updateWindowTitle();
    }
    
    /**
     * Update window title based on client mode
     */
    private void updateWindowTitle() {
        if (client != null && client.isServerMode()) {
            setTitle("Server");
            titleLabel.setText("Server");
        } else {
            setTitle("Client");
            titleLabel.setText("Client");
        }
    }
    
    /**
     * Called when client disconnects
     */
    public void onDisconnected() {
        updateConnectionStatus(false);
    }
    
    /**
     * Play notification sound for incoming messages
     */
    public void playNotificationSound() {
        if (soundEnabled) {
            SwingUtilities.invokeLater(() -> {
                try {
                    // Simple beep sound
                    Toolkit.getDefaultToolkit().beep();
                } catch (Exception e) {
                    // Ignore sound errors
                }
            });
        }
    }
    
    /**
     * Toggle sound notifications
     */
    public void toggleSound() {
        soundEnabled = !soundEnabled;
        String status = soundEnabled ? "🔊 Sound ON" : "🔇 Sound OFF";
        JOptionPane.showMessageDialog(this, status, "Sound Settings", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Modern list cell renderer for user list
     */
    private class ModernListCellRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            
            setFont(new Font("Segoe UI", Font.PLAIN, 12));
            setBorder(new EmptyBorder(5, 10, 5, 10));
            
            if (isSelected) {
                setBackground(primaryColor);
                setForeground(Color.WHITE);
            } else {
                setBackground(lightGray);
                setForeground(textColor);
            }
            
            return this;
        }
    }
}