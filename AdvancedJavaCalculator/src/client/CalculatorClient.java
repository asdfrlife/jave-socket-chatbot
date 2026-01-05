package client;

import java.net.*;
import java.io.*;
import java.util.Scanner;

public class CalculatorClient {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("localhost", 5000);

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter calculation (e.g 4 * 5): ");
        String input = sc.nextLine();

        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(
            new InputStreamReader(socket.getInputStream()));

        out.println(input);
        System.out.println(in.readLine());

        socket.close();
    }
}
