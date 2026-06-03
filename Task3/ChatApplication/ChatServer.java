// Import classes for input/output operations
import java.io.*;

// Import classes for socket programming
import java.net.*;

// Import collection classes
import java.util.*;

// Main server class
public class ChatServer {

    // Port number on which server will run
    private static final int PORT = 1234;

    // Store all connected clients
    private static Set<ClientHandler> clients = new HashSet<>();

    // Main method - entry point of the server
    public static void main(String[] args) {

        // Display server startup message
        System.out.println("Chat Server Started...");

        try (
            // Create server socket and bind it to the specified port
            ServerSocket serverSocket = new ServerSocket(PORT)
        ) {

            // Keep server running continuously
            while (true) {

                // Accept incoming client connection
                Socket socket = serverSocket.accept();

                // Display connection message
                System.out.println("New Client Connected");

                // Create a handler object for the connected client
                ClientHandler clientHandler = new ClientHandler(socket);

                // Add client to active clients list
                clients.add(clientHandler);

                // Create a separate thread for handling this client
                new Thread(clientHandler).start();
            }

        } catch (IOException e) {

            // Print error if server fails
            e.printStackTrace();
        }
    }

    // Send message to all connected clients
    static void broadcast(String message, ClientHandler sender) {

        // Loop through all connected clients
        for (ClientHandler client : clients) {

            // Do not send message back to sender
            if (client != sender) {

                // Send message to client
                client.sendMessage(message);
            }
        }
    }

    // Remove disconnected client from list
    static void removeClient(ClientHandler client) {

        clients.remove(client);
    }
}

// Class responsible for handling each connected client
class ClientHandler implements Runnable {

    // Client socket
    private Socket socket;

    // Reads incoming messages from client
    private BufferedReader reader;

    // Sends messages to client
    private PrintWriter writer;

    // Stores client's username
    private String username;

    // Constructor receives connected socket
    public ClientHandler(Socket socket) {

        // Store socket reference
        this.socket = socket;

        try {

            // Initialize input stream
            reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            // Initialize output stream
            writer = new PrintWriter(
                    socket.getOutputStream(), true);

        } catch (IOException e) {

            // Print error if stream creation fails
            e.printStackTrace();
        }
    }

    // Thread execution starts here
    @Override
    public void run() {

        try {

            // Read username sent by client
            username = reader.readLine();

            // Notify all users that a new user joined
            ChatServer.broadcast(
                    "🔵 " + username + " joined the chat",
                    this);

            // Variable to store incoming messages
            String message;

            // Continuously listen for client messages
            while ((message = reader.readLine()) != null) {

                // Broadcast received message to all clients
                ChatServer.broadcast(
                        username + ": " + message,
                        this);
            }

        } catch (IOException e) {

            // Display disconnect message on server console
            System.out.println(username + " disconnected");

        } finally {

            // Remove client from active client list
            ChatServer.removeClient(this);

            // Notify all users that client left
            ChatServer.broadcast(
                    "🔴 " + username + " left the chat",
                    this);

            try {

                // Close socket connection
                socket.close();

            } catch (IOException e) {

                // Print error if socket closing fails
                e.printStackTrace();
            }
        }
    }

    // Method used to send messages to this client
    public void sendMessage(String message) {

        // Send message through output stream
        writer.println(message);
    }
}