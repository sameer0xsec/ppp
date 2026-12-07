import java.net.*;

/**
 * UDP Client that listens on port 4000 and displays messages sent by the server.
 */
public class UDPClient {
    public static void main(String[] args) throws Exception {
        try (DatagramSocket socket = new DatagramSocket(4000)) {
            byte[] data = new byte[1000];

            while (true) {
                DatagramPacket request = new DatagramPacket(data, data.length);
                socket.receive(request);

                String str = new String(request.getData(), request.getOffset(), request.getLength());
                System.out.println(str);
            }
        }
    }
}
