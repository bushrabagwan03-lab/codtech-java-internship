// Import Swing classes for GUI components
import javax.swing.*;

// Import AWT classes for layouts
import java.awt.*;

// Import classes for input/output operations
import java.io.*;

// Import classes for socket programming
import java.net.*;



// GUI Client Class
public class ChatClientGUI extends JFrame {

        private Socket socket;
    // Area used to display chat messages
    private JTextArea chatArea;

    // Text field used for entering messages
    private JTextField messageField;

    // Button used to send messages
    private JButton sendButton;

    // Used to send messages to the server
    private PrintWriter writer;

    // Used to receive messages from the server
    private BufferedReader reader;

    // Stores username of current user
    private String username;

    // Constructor
    public ChatClientGUI() {

        // Ask user to enter a username
        username = JOptionPane.showInputDialog(
                this,
                "Enter Your Name");

        // Set application window title
        setTitle("Chat Application - " + username);

        // Set window size
        setSize(500, 400);

        // Close application when window is closed
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Use BorderLayout for arranging components
        setLayout(new BorderLayout());

        // Create chat display area
        chatArea = new JTextArea();

        // Prevent editing of chat messages
        chatArea.setEditable(false);

        // Add scrolling support to chat area
        JScrollPane scrollPane =
                new JScrollPane(chatArea);

        // Create message input field
        messageField = new JTextField();

        // Create send button
        sendButton = new JButton("Send");

        // Create bottom panel for message input and button
        JPanel panel = new JPanel(
                new BorderLayout());

        // Add text field in center of panel
        panel.add(messageField,
                BorderLayout.CENTER);

        // Add send button on right side
        panel.add(sendButton,
                BorderLayout.EAST);

        // Add chat area to center of window
        add(scrollPane,
                BorderLayout.CENTER);

        // Add input panel at bottom
        add(panel,
                BorderLayout.SOUTH);

        // Send message when button is clicked
        sendButton.addActionListener(
                e -> sendMessage());

        // Send message when Enter key is pressed
        messageField.addActionListener(
                e -> sendMessage());

        // Connect client to server
        connectToServer();

        // Make window visible
        setVisible(true);
    }

    // Method to establish connection with server
    private void connectToServer() {

        try {

            // Connect to local server running on port 1234
           socket = new Socket("localhost", 1234);



            // Create output stream for sending messages
            writer = new PrintWriter(
                    socket.getOutputStream(),
                    true);

            // Create input stream for receiving messages
            reader = new BufferedReader(
                    new InputStreamReader(
                            socket.getInputStream()));

            // Send username to server
            writer.println(username);

            // Create separate thread for receiving messages
            Thread receiveThread =
                    new Thread(() -> {

                        try {

                            // Variable to store received messages
                            String message;

                            // Continuously listen for incoming messages
                            while ((message =
                                    reader.readLine()) != null) {

                                // Display received message in chat area
                                chatArea.append(
                                        message + "\n");
                            }

                        } catch (IOException e) {

                            // Show disconnect message
                            chatArea.append(
                                    "Disconnected from server\n");
                        }
                    });

            // Start receiving thread
            receiveThread.start();

        } catch (IOException e) {

            // Show error if connection fails
            JOptionPane.showMessageDialog(
                    this,
                    "Cannot connect to server");
        }
    }

    // Method to send message to server
    private void sendMessage() {

        

        // Read message from text field
        String message =
                messageField.getText().trim();

        // Check if message is not empty
        if (!message.isEmpty()) {

            // Send message to server
            writer.println(message);

            // Display sent message in own chat window
            chatArea.append(
                    "Me: " + message + "\n");

            // Clear input field after sending
            messageField.setText("");
        }
    }

    // Main method - entry point of client application
    public static void main(String[] args) {

        // Launch GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(
                ChatClientGUI::new);
    }
}