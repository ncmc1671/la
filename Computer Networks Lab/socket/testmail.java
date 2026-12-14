import java.util.*;
import java.io.*;
import javax.net.*;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.SSLSocket;

public class testmail {
    private static DataOutputStream dos;
    public static  BufferedReader br;

    public static void main(String[] args) throws Exception{
        String user = "s2310476140@ru.ac.bd";
        String pass = "woqdyoiipgmehiru";

        String username = new String(Base64.getEncoder().encode(user.getBytes()));
        String password = new String(Base64.getEncoder().encode(pass.getBytes()));

        SSLSocket s = (SSLSocket) SSLSocketFactory.getDefault().createSocket("smtp.gmail.com", 465);
        dos = new DataOutputStream(s.getOutputStream());
        br = new  BufferedReader(new InputStreamReader(s.getInputStream()));
        send("EHLO smtp.gmail.com\r\n");
            System.out.println("SERVER: " + br.readLine());
            System.out.println("SERVER: " + br.readLine());
            System.out.println("SERVER: " + br.readLine());
            System.out.println("SERVER: " + br.readLine());
            System.out.println("SERVER: " + br.readLine());
            System.out.println("SERVER: " + br.readLine());
            System.out.println("SERVER: " + br.readLine());
            System.out.println("SERVER: " + br.readLine());
            System.out.println("SERVER: " + br.readLine());
        send("AUTH LOGIN\r\n");
            System.out.println("SERVER: " + br.readLine());
        send(username + "\r\n");
            System.out.println("SERVER: " + br.readLine());
        send(password + "\r\n");
            System.out.println("SERVER: " + br.readLine());
        send("MAIL FROM:<s2310476140@ru.ac.bd>\r\n");
            System.out.println("SERVER: " + br.readLine());
        send("RCPT TO:<tstimecode@gmail.com>\r\n");
            System.out.println("SERVER: " + br.readLine());
        send("DATA\r\n");

        send("FROM: s2310476140@ru.ac.bd\r\n");
        send("TO: tstimecode@gmail.com\r\n");
        send("Subject: Insane\r\n");
        send("get out of here!\r\n");
        send(".\r\n");
            System.out.println("SERVER: " + br.readLine());
        send("QUIT\r\n");
            System.out.println("SERVER: " + br.readLine());
    }

    private static void send(String s) throws Exception {
        dos.writeBytes(s);
        Thread.sleep(1000);
        System.out.println("CLIENT: " + s);
    }
}
