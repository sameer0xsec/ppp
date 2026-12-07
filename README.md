# Computer Networks Lab Programs (Java)

Java implementations of the Computer Networks lab exercises extracted and fixed from the lab documents.

## Programs

1. **CRC-CCITT (16-bit) Error Detection** — [`crc-ccitt/crc1.java`](crc-ccitt/crc1.java)
   - Computes the CRC codeword for input data bits and divisor bits, then verifies a received codeword for transmission errors.
   - Run:
     ```bash
     cd crc-ccitt
     javac crc1.java
     java crc1
     ```

2. **Sliding Window Protocol** — [`sliding-window/SlidingWindowProtocol.java`](sliding-window/SlidingWindowProtocol.java)
   - Simulates sliding window frame transmission with acknowledgments and NACK/timeout retransmissions.
   - Run:
     ```bash
     cd sliding-window
     javac SlidingWindowProtocol.java
     java SlidingWindowProtocol
     ```

3. **Bellman-Ford Shortest Path Algorithm** — [`bellman-ford/B.java`](bellman-ford/B.java)
   - Computes single-source shortest paths from an adjacency matrix and detects negative weight cycles.
   - Run:
     ```bash
     cd bellman-ford
     javac B.java
     java B
     ```

4. **TCP/IP Client-Server File Transfer** — [`tcp-file-transfer/`](tcp-file-transfer/)
   - [`Server.java`](tcp-file-transfer/Server.java) listens on port `4000` and returns the requested file's contents if present.
   - [`Client.java`](tcp-file-transfer/Client.java) sends a filename to `127.0.0.1:4000` and prints the returned file contents.
   - Run (in two terminals):
     ```bash
     cd tcp-file-transfer
     javac Server.java Client.java
     java Server
     # In another terminal:
     java Client
     ```

5. **UDP Datagram Client-Server Messaging** — [`udp-messaging/`](udp-messaging/)
   - [`UDPClient.java`](udp-messaging/UDPClient.java) listens on UDP port `4000` and displays incoming messages.
   - [`UDPServer.java`](udp-messaging/UDPServer.java) reads messages from standard input and sends them to `127.0.0.1:4000`.
   - Run (in two terminals):
     ```bash
     cd udp-messaging
     javac UDPClient.java UDPServer.java
     java UDPClient
     # In another terminal:
     java UDPServer
     ```
