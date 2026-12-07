import java.util.Scanner;

/**
 * Simulates a Sliding Window Protocol in the data link layer.
 */
public class SlidingWindowProtocol {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the total number of frames to send: ");
        int totalFrames = scanner.nextInt();

        System.out.print("Enter the window size: ");
        int windowSize = scanner.nextInt();

        if (windowSize <= 0) {
            System.out.println("Window size must be positive.");
            scanner.close();
            return;
        }

        int sentFrames = 0; // Tracks the first frame in the current window
        int nextFrameToSend = 0; // Tracks the next frame to send

        while (sentFrames < totalFrames) {
            // Simulate sending frames within the current window
            System.out.println("\n--- Sending Frames in Current Window ---");
            for (int i = 0; i < windowSize && (nextFrameToSend < totalFrames); i++) {
                System.out.println("Sending Frame " + nextFrameToSend);
                nextFrameToSend++;
            }

            // Simulate acknowledgment from the receiver
            System.out.print("Enter the acknowledgment for the last successfully received frame (enter -1 for NACK/timeout): ");
            int ack = scanner.nextInt();

            if (ack == -1) {
                // If NACK or timeout, retransmit all frames in the current window
                System.out.println("NACK/Timeout received. Retransmitting the current window from Frame " + sentFrames);
                nextFrameToSend = sentFrames;
            } else if (ack >= sentFrames && ack < nextFrameToSend) {
                // Valid acknowledgment received, slide the window
                System.out.println("Acknowledgment received for Frame " + ack + ". Sliding window.");
                sentFrames = ack + 1;
                nextFrameToSend = sentFrames;
            } else {
                // Invalid acknowledgment, assume retransmission is needed
                System.out.println("Invalid acknowledgment received. Retransmitting the current window from Frame " + sentFrames);
                nextFrameToSend = sentFrames;
            }
        }

        System.out.println("\nAll frames sent successfully!");
        scanner.close();
    }
}
