# Lab Programs (`ppp`)

Implementations of the Computer Networks (Java) and Web Programming (HTML / JavaScript / PHP / MySQL) lab exercises extracted and fixed from the lab documents.

## Computer Networks Lab Programs (Java)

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

6. **Leaky Bucket Algorithm** — [`leaky-bucket/LBA.java`](leaky-bucket/LBA.java)
   - Simulates congestion control using the Leaky Bucket algorithm with configurable bucket capacity, output data rate, and incoming packet sizes.
   - Run:
     ```bash
     cd leaky-bucket
     javac LBA.java
     java LBA
     ```

7. **Selective Repeat Protocol** — [`selective-repeat/SelectiveRepeat.java`](selective-repeat/SelectiveRepeat.java)
   - Simulates the Selective Repeat sliding window protocol with per-frame acknowledgment handling and retransmission tracking.
   - Run:
     ```bash
     cd selective-repeat
     javac SelectiveRepeat.java
     java SelectiveRepeat
     ```

## Web Programming Lab Programs (HTML / JS / PHP / MySQL)

1. **Simple Image Slider** — [`image-slider/index.html`](image-slider/index.html)
   - Demonstrates JavaScript events (`onclick`, `onmouseover`, `onchange`) and timers (`setTimeout`, `setInterval`) with bundled slide images (`image1.jpg`–`image3.jpg`).
   - Run: open `image-slider/index.html` in a browser (or serve with `python3 -m http.server`).

2. **Simple Quiz Application** — [`quiz-app/index.html`](quiz-app/index.html)
   - Implements a multiple-choice quiz using JavaScript functions, arrays, and objects.
   - Run: open `quiz-app/index.html` in a browser.

3. **Fetch API Example** — [`fetch-api-users/index.html`](fetch-api-users/index.html)
   - Fetches and displays user names from `https://jsonplaceholder.typicode.com/users` via the Fetch API without reloading the page.
   - Run: open `fetch-api-users/index.html` in a browser.

4. **PHP & MySQL Student CRUD** — [`student-crud-php/`](student-crud-php/)
   - [`schema.sql`](student-crud-php/schema.sql) creates the `college` database and `student` table with an initial record.
   - [`index.php`](student-crud-php/index.php) performs Create, Read, Update, and Delete operations on the `student` table using `mysqli`.
   - Run:
     ```bash
     mysql -u root < student-crud-php/schema.sql
     php -S localhost:8000 -t student-crud-php
     ```

