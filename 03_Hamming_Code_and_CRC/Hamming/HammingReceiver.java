import java.net.*;


public class HammingReceiver {


    static int calculateParity(int h[], int n, int p) {
        int parity = 0;


        for (int i = p; i <= n; i += 2 * p) {
            for (int j = i; j < i + p && j <= n; j++) {
                parity ^= h[j];
            }
        }


        return parity;
    }


    public static void main(String[] args) throws Exception {


        // NETWORK COMMUNICATION


        DatagramSocket socket = new DatagramSocket(5000);


        byte[] buffer = new byte[1024];


        DatagramPacket packet = new DatagramPacket(
                buffer, buffer.length);


        System.out.println("Waiting for sender...");


        socket.receive(packet);


        String received = new String(
                packet.getData(), 0, packet.getLength());


        System.out.println("Received Message: " + received);


        socket.close();


        // HAMMING CODE LOGIC


        int n = received.length();
        int h[] = new int[n + 1];


        // Store bits in reverse order
        for (int i = n; i >= 1; i--) {
            h[i] = received.charAt(n - i) - '0';
        }


        // Detect error
        int error = 0;


        for (int p = 1; p <= n; p *= 2) {
            if (calculateParity(h, n, p) != 0) {
                error += p;
            }
        }


        // Correct error
        if (error == 0) {
            System.out.println("No error detected.");
        } else if (error <= n) {
            System.out.println("Error at position: " + error);


            h[error] ^= 1;


            System.out.print("Corrected Message: ");


            for (int i = n; i >= 1; i--) {
                System.out.print(h[i]);
            }


            System.out.println();
        } else {
            System.out.println("Error cannot be corrected.");
            return;
        }


        // Extract original data
        String data = "";


        for (int i = n; i >= 1; i--) {
            if ((i & (i - 1)) != 0) {
                data += h[i];
            }
        }


        System.out.println("Original Data: " + data);


        // Convert binary to ASCII
        char ch = (char) Integer.parseInt(data, 2);


        System.out.println("Original Character: " + ch);
    }
}
