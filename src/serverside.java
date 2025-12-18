import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class serverside {
    public static void main(String[] args) {
        try {

            ServerSocket serverSocket = new ServerSocket(8000);
            System.out.println("Chatbot Server is running...");

            Socket socket = serverSocket.accept();
            System.out.println("Client connected.");

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(
                    socket.getOutputStream(), true);

            String message;


            while ((message = input.readLine()) != null) {

                if (message.equalsIgnoreCase("hi")) {
                    output.println("Hello! How can I help you?");
                }
                else if (message.equalsIgnoreCase("how are you")) {
                    output.println("I am fine. Thank you!");
                }
                else if (message.equalsIgnoreCase("bye")) {
                    output.println("Goodbye! Have a nice day.");
                    break;
                }
                else {
                    output.println("Sorry, I do not understand.");
                }
            }
            socket.close();
            serverSocket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
