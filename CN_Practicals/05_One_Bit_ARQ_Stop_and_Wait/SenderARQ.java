import java.io.*;
import java.net.*;
import java.util.Scanner;


public class SenderARQ {


    public static void main(String[] args) throws Exception {


        Scanner sc = new Scanner(System.in);


        Socket s = new Socket("127.0.0.1", 3333);


        s.setSoTimeout(2000);


        DataInputStream din = new DataInputStream(s.getInputStream());


        DataOutputStream dout = new DataOutputStream(s.getOutputStream());


        System.out.print("Enter number of frames: ");
        int n = sc.nextInt();


        int base = 0;
        int seq = 0;


        while (base < n) {


            System.out.println("\nSending Frame " + base + " (Seq " + seq + ")");


            dout.writeUTF("FRAME " + base + " " + seq);
            dout.flush();


            try {


                String ack = din.readUTF();


                System.out.println(ack + " received");


                if (ack.equals("ACK " + seq)) {


                    base++;
                    seq = 1 - seq;
                }


            } catch (SocketTimeoutException e) {


                System.out.println("Timeout for Frame " + base);
                System.out.println("Retransmitting Frame " + base);
            }
        }


        dout.writeUTF("stop");
        dout.flush();


        System.out.println("\nAll frames transmitted successfully.");


        din.close();
        dout.close();
        s.close();
        sc.close();
    }
}
