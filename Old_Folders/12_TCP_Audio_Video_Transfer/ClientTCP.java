import java.io.*;
import java.net.*;


public class ClientTCP {


    static final String SERVER_IP = "127.0.0.1";
    static final int PORT = 5000;


    public static void main(String[] args) {


        System.out.println("Connecting to peer/server...");


        try (
            Socket socket = new Socket(SERVER_IP, PORT);


            DataInputStream din =
                new DataInputStream(socket.getInputStream());


            DataOutputStream dout =
                new DataOutputStream(socket.getOutputStream())
        ) {


            System.out.println("Connected to peer/server.");


            while (true) {


                String command = din.readUTF();


                // 1. Audio and Video File Transfer


                if (command.equals("AUDIO") ||
                    command.equals("VIDEO")) {


                    // Receive file information


                    String fileName = din.readUTF();
                    long fileSize = din.readLong();


                    System.out.println("Receiving: " + fileName);
                    System.out.println("File size: " + fileSize + " bytes");


                    try (FileOutputStream fos =
                             new FileOutputStream("received_" + fileName)) {


                        byte[] buffer = new byte[4096];
                        int bytesRead;


                        long remaining = fileSize;


                        while (remaining > 0) {


                            bytesRead = din.read(
                                buffer, 0,
                                (int) Math.min(buffer.length, remaining)
                            );


                            if (bytesRead == -1) {
                                throw new EOFException("Incomplete file");
                            }


                            fos.write(buffer, 0, bytesRead);


                            remaining -= bytesRead;
                        }
                    }


                    System.out.println("File received successfully.");


                    dout.writeUTF("File received successfully.");
                    dout.flush();
                }


                // 2. Exit


                else if (command.equals("EXIT")) {


                    System.out.println("Server closed the connection.");
                    break;
                }
            }
        }


        catch (Exception e) {
            System.out.println("Connection error: " + e.getMessage());
        }
    }
}
