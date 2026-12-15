import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Scanner;

public class clienttest {
    private static final int port = 5000; 
    
    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "localhost";

        try (Socket socket = new  Socket()) {
            socket.connect(new InetSocketAddress(host, port), 5000);

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            Scanner key = new Scanner(System.in);

            System.out.println("connected to " + host);
            System.out.println("Commands: Hi, Date, Time, IP, Bye");

            while (true) {
                System.out.println("Client:  ");
                if(!key.hasNextLine()) break;
                out.println(key.nextLine().trim());
                String response = in.readLine();

                if(response == null) {
                    System.out.println("Server closed the connection.");
                    break;
                }
                System.out.println("Server: " + response);
                if(response.equals("Goodbye"))break;
            }


        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
