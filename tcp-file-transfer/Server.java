import java.io.*;
import java.net.*;
import java.util.Scanner;

/**
 * TCP Server that receives a filename from a client and sends back its contents if present.
 */
public class Server {
    public static void main(String[] args) throws Exception {
        System.out.println("Server ready for communication...");

        try (ServerSocket serverSocket = new ServerSocket(4000);
             Socket socket = serverSocket.accept();
             Scanner sin = new Scanner(socket.getInputStream());
             PrintWriter pWriter = new PrintWriter(socket.getOutputStream(), true)) {

            String fname = sin.next();
            File file = new File(fname);

            if (file.exists() && file.isFile()) {
                try (Scanner fin = new Scanner(file)) {
                    while (fin.hasNextLine()) {
                        pWriter.println(fin.nextLine());
                    }
                }
                System.out.println("File sent successfully to client.");
            } else {
                pWriter.println("File not found on server.");
                System.out.println("Requested file not found.");
            }
        }
    }
}
