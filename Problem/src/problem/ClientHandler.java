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
        	 InputStream is = clientSocket.getInputStream();
             // raw byte stream from the client socket
             InputStreamReader isr = new InputStreamReader(is);
             // InputStreamReader reads bytes and turn it into characters
             BufferedReader br = new BufferedReader(isr);
             // Efficient text reading

             OutputStream os = clientSocket.getOutputStream();
             // Retrieves the raw byte stream connected to the client
             PrintWriter out = new PrintWriter(os, true);
             // printwriter lets us send readable data
             // true is used for autoflushing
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

