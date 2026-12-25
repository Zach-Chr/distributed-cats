import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;

/** Écoute sur un port et transmet chaque ligne reçue à onMessage. */
public class NetworkServer implements Runnable {
    private final ServerSocket server;
    private final Consumer<String> onMessage;

    public NetworkServer(int port, Consumer<String> onMessage) throws IOException {
        this.server = new ServerSocket(port); // réserve le port
        this.onMessage = onMessage;
    }

    @Override
    public void run() {
        while (!server.isClosed()) {
            try (Socket socket = server.accept(); // attend une connexion
                 BufferedReader in = new BufferedReader(new InputStreamReader(
                         socket.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = in.readLine()) != null) {
                    onMessage.accept(line);
                }
            } catch (IOException e) {
                if (!server.isClosed()) {
                    System.err.println("Erreur de réception : " + e.getMessage());
                }
            }
        }
    }

    public void stop() throws IOException {
        server.close();
    }
}
