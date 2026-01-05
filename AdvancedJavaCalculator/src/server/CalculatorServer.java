package server;

import java.net.*;
import java.io.*;
import java.util.*;
import model.Calculation;
import db.Database;

public class CalculatorServer {

    private static List<Calculation<Double>> history =
        Collections.synchronizedList(new ArrayList<>());

    public static void main(String[] args) throws Exception {
        ServerSocket serverSocket = new ServerSocket(5000);
        System.out.println("Calculator Server running on port 5000");

        while (true) {
            Socket client = serverSocket.accept();
            new ClientHandler(client).start();
        }
    }

    static class ClientHandler extends Thread {
        Socket socket;

        ClientHandler(Socket socket) {
            this.socket = socket;
        }

        public void run() {
            try {
                BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

                String input = in.readLine();
                String[] p = input.split(" ");

                double a = Double.parseDouble(p[0]);
                String op = p[1];
                double b = Double.parseDouble(p[2]);

                double result = CalculatorEngine.calculate(a, b, op);

                Calculation<Double> c =
                    new Calculation<>(a, b, op, result);

                history.add(c);
                Database.save(c);

                out.println("Result = " + result);
                socket.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
