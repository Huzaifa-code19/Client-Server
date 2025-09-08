package problem;

import java.io.*;
import java.net.*;

public class Client {
    public static void main(String args[]) throws IOException {
        Socket socket = new Socket("localhost", 1234);

        BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        String input;
        while (true) {
            System.out.print("Client: ");
            input = userInput.readLine(); // Take input from terminal
            out.println(input);

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Disconnected from server.");
                break;
            }

            String response = in.readLine();
            System.out.println("Server says: " + response);
        }

        socket.close();
    }
}

