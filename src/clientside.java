import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class clientside {

    public static void main(String[] args) {
        try {

            Socket socket = new Socket("localhost", 8000);

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(
                    socket.getOutputStream(), true);

            Scanner scanner = new Scanner(System.in);
            String message;

            while (true) {
                System.out.print("You: ");
                message = scanner.nextLine();
                output.println(message);

                String reply = input.readLine();
                System.out.println("Bot: " + reply);

                if (message.equalsIgnoreCase("bye")) {
                    break;
                }
            }

            socket.close();
            scanner.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
