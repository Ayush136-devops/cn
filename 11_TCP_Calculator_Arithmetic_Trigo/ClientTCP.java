import java.io.*;
import java.net.*;


public class ClientTCP {


    static final String SERVER_IP = "127.0.0.1";
    static final int PORT = 5000;


    public static void main(String[] args) {


        System.out.println(
            "Connecting to peer/server..."
        );


        try (
            Socket socket =
                new Socket(SERVER_IP, PORT);


            DataInputStream din =
                new DataInputStream(
                    socket.getInputStream()
                );


            DataOutputStream dout =
                new DataOutputStream(
                    socket.getOutputStream()
                )
        ) {


            System.out.println(
                "Connected to peer/server."
            );


            while (true) {


                String command = din.readUTF();


                // 1. Calculator (Arithmetic)


                if (command.equals("ARITHMETIC")) {


                    double num1 =
                        din.readDouble();


                    String operator =
                        din.readUTF();


                    double num2 =
                        din.readDouble();


                    double result;


                    switch (operator) {


                        case "+":


                            result =
                                num1 + num2;


                            break;


                        case "-":


                            result =
                                num1 - num2;


                            break;


                        case "*":


                            result =
                                num1 * num2;


                            break;


                        case "/":


                            if (num2 == 0) {


                                dout.writeUTF(
                                    "Error: Division by zero"
                                );


                                dout.flush();


                                continue;
                            }


                            result =
                                num1 / num2;


                            break;


                        default:


                            dout.writeUTF(
                                "Error: Invalid operator"
                            );


                            dout.flush();


                            continue;
                    }


                    System.out.println(
                        "Calculating: " +
                        num1 + " " +
                        operator + " " +
                        num2
                    );


                    dout.writeUTF(
                        "Result = " + result
                    );


                    dout.flush();
                }


                // 2. Calculator (Trigo)


                else if (
                    command.equals("TRIGONOMETRY")
                ) {


                    String function =
                        din.readUTF();


                    double angle =
                        din.readDouble();


                    // Convert degrees to radians
                    double radians =
                        Math.toRadians(angle);


                    double result;


                    switch (function) {


                        case "sin":


                            result =
                                Math.sin(radians);


                            break;


                        case "cos":


                            result =
                                Math.cos(radians);


                            break;


                        case "tan":


                            result =
                                Math.tan(radians);


                            break;


                        default:


                            dout.writeUTF(
                                "Error: Invalid trigonometric function"
                            );


                            dout.flush();


                            continue;
                    }


                    System.out.println(
                        "Calculating " +
                        function +
                        "(" +
                        angle +
                        " degrees)"
                    );


                    dout.writeUTF(
                        "Result = " +
                        String.format(
                            "%.6f",
                            result
                        )
                    );


                    dout.flush();
                }


                // 3. Exit


                else if (command.equals("EXIT")) {


                    System.out.println(
                        "Server closed the connection."
                    );


                    break;
                }
            }


        }
        catch (Exception e) {


            System.out.println(
                "Connection error: " +
                e.getMessage()
            );
        }
    }
}
