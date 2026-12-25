import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

/** Envoie un message à un autre nœud. */
public class NetworkClient {
    public static boolean sendTo(Node dest, String message) {
        try (Socket socket = new Socket(dest.host(), dest.port());
             PrintWriter out = new PrintWriter(new OutputStreamWriter(
                     socket.getOutputStream(), StandardCharsets.UTF_8), true)) {
            out.println(message); // un message = une ligne
            return !out.checkError();
        } catch (IOException e) {
            System.err.println("Nœud " + dest.id() + " injoignable : " + e.getMessage());
            return false;
        }
    }
}
