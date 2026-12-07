import java.net.*;
import java.util.Scanner;

/**
 * UDP Server that reads messages from standard input and sends them to the UDP client on port 4000.
 */
public class UDPServer {
    public static void main(String[] args) throws Exception {
        try (Scanner in = new Scanner(System.in);
             DatagramSocket socket = new DatagramSocket()) {

            InetAddress iAddress = InetAddress.getByName("127.0.0.1");
            while (true) {
                System.out.print("Enter message: ");
                if (!in.hasNextLine()) {
                    break;
                }
                String msg = in.nextLine();
                byte[] code = msg.getBytes();

                DatagramPacket request = new DatagramPacket(code, code.length, iAddress, 4000);
                socket.send(request);
            }
        }
    }
}
