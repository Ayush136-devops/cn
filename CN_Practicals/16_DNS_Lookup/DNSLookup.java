import java.net.*;
import java.util.Scanner;

public class DNSLookup {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Forward DNS Lookup");
        System.out.println("2. Reverse DNS Lookup");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        try {
            if (choice == 1) {

                System.out.print("Enter domain name: ");
                String domain = sc.next();

                InetAddress address = InetAddress.getByName(domain);

                System.out.println("IP Address: " +
                        address.getHostAddress());

            } else if (choice == 2) {

                System.out.print("Enter IP address: ");
                String ip = sc.next();

                InetAddress address = InetAddress.getByName(ip);

                System.out.println("Hostname: " +
                        address.getCanonicalHostName());

            } else {
                System.out.println("Invalid choice");
            }

        } catch (UnknownHostException e) {
            System.out.println("Host not found");
        }

        sc.close();
    }
}
