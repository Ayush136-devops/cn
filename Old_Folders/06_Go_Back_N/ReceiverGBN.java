import java.io.*;
import java.net.*;
import java.util.Scanner;


public class ReceiverGBN {


    public static void main(String[] args) throws Exception {


        Scanner sc = new Scanner(System.in);


        ServerSocket ss = new ServerSocket(3333);


        System.out.print("Enter frame number to simulate loss: ");
        int lostFrame = sc.nextInt();


        System.out.println("Waiting for sender...");


        Socket s = ss.accept();


        System.out.println("Sender connected!");


        DataInputStream din =
                new DataInputStream(s.getInputStream());


        DataOutputStream dout =
                new DataOutputStream(s.getOutputStream());


        int expected = 0;


        while (true) {


            String str = din.readUTF();


            if (str.equals("stop")) {
                break;
            }


            int frame = Integer.parseInt(str.split(" ")[1]);


            if (frame == lostFrame) {


                System.out.println("\nFrame " + frame + " LOST!");


                lostFrame = -1;
                continue;
            }


            if (frame == expected) {


                System.out.println("\nFrame " + frame + " received");


                expected++;


            } else {


                System.out.println("\nFrame " + frame +
                        " discarded (waiting for Frame " + expected + ")");
            }


            dout.writeUTF("ACK " + (expected - 1));
            dout.flush();


            System.out.println("ACK " + (expected - 1) + " sent");
        }


        din.close();
        dout.close();
        s.close();
        ss.close();
        sc.close();


        System.out.println("Receiver stopped.");
    }
}
