import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    private static final int PORT = 5000;

    public static void main(String[] args) {
        // Pass the server's IP as an argument, e.g. java Client 192.168.0.105
        String host = args.length > 0 ? args[0] : "localhost";

        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(host, PORT), 5000);  // 5 s timeout

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            Scanner keyboard = new Scanner(System.in);

            System.out.println("Connected to " + host);
            System.out.println("Commands: Hi, Date, Time, IP, Bye");

            while (true) {
                System.out.print("Client: ");
                if (!keyboard.hasNextLine()) break;

                out.println(keyboard.nextLine().trim());
                String response = in.readLine();

                if (response == null) {
                    System.out.println("Server closed the connection.");
                    break;
                }
                System.out.println("Server: " + response);

                if (response.equals("Goodbye")) break;
            }
            System.out.println("Connection closed.");
        } catch (IOException e) {
            System.out.println("Connection error: " + e.getMessage());
        }
    }
}