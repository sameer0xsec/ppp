import java.util.Scanner;
public class SelectiveRepeat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of frames: ");
        int n = sc.nextInt();
        System.out.print("Enter the window size: ");
        int windowSize = sc.nextInt();
        boolean[] ack = new boolean[n];
        System.out.println("\n--- Selective Repeat Protocol ---");
        int base = 0;
        while (base < n) {
            System.out.println("\nSender Window:");
            int end = Math.min(base + windowSize, n);
            for (int i = base; i < end; i++) {
                if (!ack[i]) {
                    System.out.println("Sending Frame " + (i + 1));
                }
            }
System.out.println("\nEnter the frame number for which ACK is received (0 for no ACK):");
            int receivedAck = sc.nextInt();
            if (receivedAck >= 1 && receivedAck <= n) {
                ack[receivedAck - 1] = true;
                System.out.println("ACK received for Frame " + receivedAck);
            } else {
                System.out.println("No ACK received. Frame will be retransmitted.");
            }

            // Slide the sender window
            while (base < n && ack[base]) {
                base++;
            }

            // Retransmit unacknowledged frames
            for (int i = base; i < end; i++) {
                if (!ack[i]) {
                    System.out.println("Frame " + (i + 1) + " is waiting for ACK.");
                }
            }
        }

        System.out.println("\nAll frames transmitted successfully!");
        sc.close();
    }}
