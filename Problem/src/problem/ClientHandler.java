package problem;


import java.io.*;
import java.net.*;

public class ClientHandler extends Thread {
    private Socket clientSocket;

    public ClientHandler(Socket socket) {
        this.clientSocket = socket;
    }

    public void run() {
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

            String message;
            while ((message = br.readLine()) != null) {
                System.out.println("Client says: " + message);

                if (message.equalsIgnoreCase("exit")) {
                    System.out.println("Client disconnected.");
                    break;
                }

                out.println(message); // Echo back
                System.out.println("Server says: " + message);
            }

            clientSocket.close();

        } catch (IOException e) {
            System.out.println("Exception in client handler: " + e.getMessage());
        }
    }
}

