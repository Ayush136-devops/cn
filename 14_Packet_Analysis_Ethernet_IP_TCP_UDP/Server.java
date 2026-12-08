import java.io.*;
import java.net.*;


public class Server {


    public static void main(String[] args) throws Exception {


        // TCP Communication
        ServerSocket serverSocket = new ServerSocket(5000);
        DatagramSocket udpSocket = new DatagramSocket(6000);


        System.out.println("Waiting for TCP connection...");


        Socket socket = serverSocket.accept();


        DataInputStream din =
            new DataInputStream(socket.getInputStream());


        DataOutputStream dout =
            new DataOutputStream(socket.getOutputStream());


        System.out.println("TCP Client: " + din.readUTF());


        dout.writeUTF("Hello from TCP Server");


        socket.close();
        serverSocket.close();


        // UDP Communication
        System.out.println("Waiting for UDP packet...");


        byte[] buffer = new byte[1024];


        DatagramPacket packet =
            new DatagramPacket(buffer, buffer.length);


        udpSocket.receive(packet);


        String message = new String(
            packet.getData(), 0, packet.getLength()
        );


        System.out.println("UDP Client: " + message);


        byte[] reply = "Hello from UDP Server".getBytes();


        DatagramPacket response = new DatagramPacket(
            reply, reply.length,
            packet.getAddress(), packet.getPort()
        );


        udpSocket.send(response);


        udpSocket.close();
    }
}
