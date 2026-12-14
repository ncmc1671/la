import java.io.*;
import java.net.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Server {
    private static final int PORT = 5000;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server listening on port " + PORT + "...");

            while (true) {
                Socket client = serverSocket.accept();   // connection establishment
                new Thread(() -> handleClient(client)).start();
            }
        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }

    private static void handleClient(Socket socket) {
        String clientIp = socket.getInetAddress().getHostAddress();
        System.out.println("Connected: " + clientIp);

        // try-with-resources closes the streams and socket (connection termination)
        try (Socket s = socket;
             BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
             PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {

            String request;
            while ((request = in.readLine()) != null) {
                request = request.trim();
                System.out.println(clientIp + " -> " + request);

                if (request.equalsIgnoreCase("Bye")) {
                    out.println("Goodbye");
                    break;
                }
                out.println(respond(request, s));
            }
        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        }
        System.out.println("Disconnected: " + clientIp);
    }

    private static String respond(String request, Socket socket) throws IOException {
        switch (request.toLowerCase()) {
            case "hi":
                return "Hello";
            case "date":
                return LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
            case "time":
                return LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
            case "ip":
                return serverIp(socket);
            default:
                return "Unknown command";
        }
    }

    private static String serverIp(Socket socket) {
        try {
            InetAddress address = InetAddress.getLocalHost();
            if (!address.isLoopbackAddress()) {
                return address.getHostAddress();
            }
        } catch (UnknownHostException e) {
            // fall through to the socket address
        }
        // Some Linux systems map the hostname to 127.0.1.1,
        // so use the address the client actually connected to
        return socket.getLocalAddress().getHostAddress();
    }
}