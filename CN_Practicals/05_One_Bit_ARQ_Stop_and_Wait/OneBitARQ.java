import java.util.Scanner;


public class OneBitARQ {


    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);


        System.out.print("Enter number of frames: ");
        int n = sc.nextInt();


        System.out.print("Enter frame number whose ACK is lost: ");
        int lostFrame = sc.nextInt();


        int base = 0;
        int seq = 0;
        int expected = 0;


        System.out.println("\n--- One Bit ARQ Simulation ---");


        while (base < n) {


            System.out.println("\nSending Frame " + base +
                    " (Seq " + seq + ")");


            if (seq == expected) {


                System.out.println("Frame " + base + " received");
                expected = 1 - expected;


            } else {


                System.out.println("Duplicate frame discarded");
            }


            if (base == lostFrame) {


                System.out.println("ACK " + seq + " LOST!");
                System.out.println("Timeout for Frame " + base);
                System.out.println("Retransmitting Frame " + base);


                lostFrame = -1;
                continue;
            }


            System.out.println("ACK " + seq + " received");


            base++;
            seq = 1 - seq;
        }


        System.out.println("\nAll frames transmitted successfully.");


        sc.close();
    }
}
