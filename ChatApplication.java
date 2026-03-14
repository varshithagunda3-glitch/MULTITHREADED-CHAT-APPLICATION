import java.io.*;
import java.net.*;
import java.util.*;

public class ChatApplication {

    static Vector<ClientHandler> clients = new Vector<>();

    public static void main(String[] args) {

        if (args.length > 0 && args[0].equalsIgnoreCase("server")) {
            startServer();
        } else {
            startClient();
        }
    }

    // SERVER
    public static void startServer() {
        try {
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Chat Server Started on Port 5000...");

            while (true) {

                Socket socket = serverSocket.accept();
                System.out.println("New Client Connected");

                ClientHandler client = new ClientHandler(socket);
                clients.add(client);

                Thread t = new Thread(client);
                t.start();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // CLIENT
    public static void startClient() {
        try {

            Socket socket = new Socket("localhost", 5000);

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter output = new PrintWriter(
                    socket.getOutputStream(), true);

            BufferedReader userInput = new BufferedReader(
                    new InputStreamReader(System.in));

            System.out.println("Connected to Chat Server");

            // Thread to read messages
            Thread readThread = new Thread(() -> {
                try {
                    String msg;
                    while ((msg = input.readLine()) != null) {
                        System.out.println(msg);
                    }
                } catch (Exception e) {
                    System.out.println("Connection closed");
                }
            });

            readThread.start();

            String message;

            while ((message = userInput.readLine()) != null) {
                output.println(message);
            }

        } catch (Exception e) {
            System.out.println("Unable to connect to server");
        }
    }

    // CLIENT HANDLER
    static class ClientHandler implements Runnable {

        Socket socket;
        BufferedReader input;
        PrintWriter output;

        public ClientHandler(Socket socket) {

            this.socket = socket;

            try {

                input = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

                output = new PrintWriter(
                        socket.getOutputStream(), true);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public void run() {

            String message;

            try {

                while ((message = input.readLine()) != null) {

                    System.out.println("Client: " + message);

                    for (ClientHandler client : clients) {
                        client.output.println(message);
                    }
                }

            } catch (Exception e) {
                System.out.println("Client disconnected");
            }
        }
    }
}