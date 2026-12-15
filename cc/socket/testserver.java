import java.io.*;
import java.net.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class testserver {
        private static final int port = 5000;

        public static void main(String[] args) {
            try (ServerSocket serverSocket = new ServerSocket(port)){
                System.out.println("Server listening on port " + port + "...");
                while (true) {
                    Socket client = serverSocket.accept();
                    new Thread(() -> handleClient(client)).start(); 
                }
            } catch (Exception e) {
                System.out.println("Server Error!!!");
            }
        }

        private static void handleClient(Socket socket){
            String clientIP = socket.getInetAddress().getHostAddress();
            System.out.println("Connected: " + clientIP);

            try (Socket s = socket;
                BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                PrintWriter out = new PrintWriter(s.getOutputStream(), true)){
                
                    String request;
                    while ((request = in.readLine()) != null) {
                        request = request.trim();
                        System.out.println(clientIP + " -> " + request);
                        
                        if(request.equalsIgnoreCase("bye")) {
                            out.println("Goodbye");
                            break;
                        }
                        out.println(respond(request, s));
                    }
            } catch (Exception e) {
                System.out.println("Client error: " + e.getMessage());
            }
            System.out.println("Disconnected: " + clientIP);
        }

        private static String respond(String request, Socket socket) throws IOException {
            switch (request.toLowerCase()) {
                case "hi":
                    return "Hello";
                case "date":
                    return LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
                case "time":
                    return LocalTime.now().format(DateTimeFormatter.ofPattern("HH-mm-ss"));
                case "ip":
                    return InetAddress.getLocalHost().getHostAddress();
                default:
                    return "Unknowm command";
            }
        }
}
