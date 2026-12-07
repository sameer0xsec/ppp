import java.io.*;
import java.net.*;
import java.util.Scanner;

/**
 * TCP Client that requests a file by name from the server and prints its contents.
 */
public class Client {
    public static void main(String[] args) throws Exception {
        try (Scanner s = new Scanner(System.in)) {
            System.out.println("Enter file name to request from server:");
            String fname = s.next();

            try (Socket socket = new Socket("127.0.0.1", 4000);
                 PrintWriter pwWriter = new PrintWriter(socket.getOutputStream(), true);
                 Scanner sin = new Scanner(socket.getInputStream())) {

                pwWriter.println(fname);

                System.out.println("\n--- File Contents from Server ---");
                while (sin.hasNextLine()) {
                    System.out.println(sin.nextLine());
                }
            }
        }
    }
}
