import java.io.*;
import java.net.*;


public class Client {


    public static void main(String[] args) throws Exception {


        String IP = "127.0.0.1";


        // TCP Communication
        Socket socket = new Socket(IP, 5000);


        DataInputStream din =
            new DataInputStream(socket.getInputStream());


        DataOutputStream dout =
            new DataOutputStream(socket.getOutputStream());


        dout.writeUTF("Hello from TCP Client");


        System.out.println("TCP Server: " + din.readUTF());


        socket.close();


        // UDP Communication
        DatagramSocket udpSocket = new DatagramSocket();


        byte[] data = "Hello from UDP Client".getBytes();


        DatagramPacket packet = new DatagramPacket(
            data, data.length,
            InetAddress.getByName(IP), 6000
        );


        udpSocket.send(packet);


        byte[] buffer = new byte[1024];


        DatagramPacket response =
            new DatagramPacket(buffer, buffer.length);


        udpSocket.receive(response);


        String message = new String(
            response.getData(), 0, response.getLength()
        );


        System.out.println("UDP Server: " + message);


        udpSocket.close();
    }
}
