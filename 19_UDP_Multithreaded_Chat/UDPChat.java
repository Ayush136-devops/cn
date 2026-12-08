import java.io.*;
import java.net.*;

public class UDPChat {

    static final int PORT = 5000;
    static final int BUFFER_SIZE = 1024;

    static DatagramSocket socket;
    static InetAddress peerAddress;
    static int peerPort;

    public static void main(String[] args) throws IOException {

        if (args.length == 0) {
            System.out.println("Usage: java UDPChat server");
            System.out.println("       java UDPChat client <server-ip>");
            return;
        }

        if (args[0].equals("server")) {

            socket = new DatagramSocket(PORT);
            System.out.println("Server started on UDP port " + PORT);
            System.out.println("Waiting for client...");

            // UDP is connectionless, so the server learns the
            // client's address from the first packet it receives
            byte[] buffer = new byte[BUFFER_SIZE];
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            socket.receive(packet);

            peerAddress = packet.getAddress();
            peerPort = packet.getPort();

            System.out.println("Client joined: " + peerAddress.getHostAddress() + ":" + peerPort);

        } else {

            if (args.length < 2) {
                System.out.println("Usage: java UDPChat client <server-ip>");
                return;
            }

            socket = new DatagramSocket();
            peerAddress = InetAddress.getByName(args[1]);
            peerPort = PORT;

            // First packet tells the server who we are
            send("JOIN");
        }

        chat();
    }

    static void send(String msg) throws IOException {

        byte[] data = msg.getBytes();
        DatagramPacket packet = new DatagramPacket(data, data.length, peerAddress, peerPort);
        socket.send(packet);
    }

    static void chat() throws IOException {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in));

        System.out.println("Connected! Type exit to stop.");

        // Receiver thread
        Thread receiver = new Thread(() -> {
            try {
                byte[] buffer = new byte[BUFFER_SIZE];

                while (true) {

                    DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                    socket.receive(packet);

                    String msg = new String(packet.getData(), 0, packet.getLength());

                    if (msg.equals("JOIN"))
                        continue;

                    System.out.println("Peer: " + msg);

                    if (msg.equalsIgnoreCase("exit")) {
                        System.out.println("Peer left the chat.");
                        socket.close();
                        System.exit(0);
                    }
                }

            } catch (IOException e) {
                // Socket closed after we typed exit - normal shutdown
                if (!socket.isClosed())
                    System.out.println("Receiver error: " + e.getMessage());
            }
        });

        receiver.setDaemon(true);
        receiver.start();

        // Sender (main thread)
        String msg;

        while ((msg = br.readLine()) != null) {

            send(msg);

            if (msg.equalsIgnoreCase("exit"))
                break;
        }

        socket.close();
    }
}
