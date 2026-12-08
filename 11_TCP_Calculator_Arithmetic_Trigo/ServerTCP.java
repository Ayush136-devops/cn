import java.io.*;
import java.net.*;


public class ServerTCP {


    static final int PORT = 5000;


    public static void main(String[] args) {


        System.out.println("Server started.");
        System.out.println(
            "Waiting for peer connection on port " + PORT + "..."
        );


        try (
            ServerSocket serverSocket = new ServerSocket(PORT);
            Socket socket = serverSocket.accept();


            DataInputStream din =
                new DataInputStream(socket.getInputStream());


            DataOutputStream dout =
                new DataOutputStream(socket.getOutputStream());


            BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in))
        ) {


            System.out.println(
                "Peer connected: " +
                socket.getInetAddress().getHostAddress()
            );


            while (true) {


                System.out.println();
                System.out.println("--- TCP PEER MENU ---");
                System.out.println("1. Arithmetic Calculator");
                System.out.println("2. Trigonometry Calculator");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");


                String choice = br.readLine();


                // 1. Calculator (Arithmetic)


                if (choice.equals("1")) {


                    System.out.print(
                        "Enter first number: "
                    );


                    double num1 =
                        Double.parseDouble(br.readLine());


                    System.out.print(
                        "Enter operator (+ - * /): "
                    );


                    String operator = br.readLine();


                    System.out.print(
                        "Enter second number: "
                    );


                    double num2 =
                        Double.parseDouble(br.readLine());


                    dout.writeUTF("ARITHMETIC");


                    dout.writeDouble(num1);
                    dout.writeUTF(operator);
                    dout.writeDouble(num2);


                    dout.flush();


                    String result = din.readUTF();


                    System.out.println(
                        "Result from peer: " + result
                    );
                }






                // 2. Calculator (Trigo)


                else if (choice.equals("2")) {


                    System.out.println("1. sin");
                    System.out.println("2. cos");
                    System.out.println("3. tan");


                    System.out.print("Enter choice: ");


                    String trigChoice = br.readLine();


                    String function;


                    if (trigChoice.equals("1")) {
                        function = "sin";
                    }
                    else if (trigChoice.equals("2")) {
                        function = "cos";
                    }
                    else if (trigChoice.equals("3")) {
                        function = "tan";
                    }
                    else {
                        System.out.println(
                            "Invalid choice."
                        );
                        continue;
                    }


                    System.out.print(
                        "Enter angle in degrees: "
                    );


                    double angle =
                        Double.parseDouble(br.readLine());


                    dout.writeUTF("TRIGONOMETRY");


                    dout.writeUTF(function);


                    dout.writeDouble(angle);


                    dout.flush();


                    String result = din.readUTF();


                    System.out.println(
                        "Result from peer: " + result
                    );
                }


                // 3. Exit


                else if (choice.equals("3")) {


                    dout.writeUTF("EXIT");
                    dout.flush();


                    System.out.println(
                        "Connection closed."
                    );


                    break;
                }




                else {


                    System.out.println(
                        "Invalid choice."
                    );
                }
            }


        }
        catch (Exception e) {


            System.out.println(
                "Error: " + e.getMessage()
            );
        }
    }
}
