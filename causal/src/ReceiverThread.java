import java.io.IOException;
import java.util.concurrent.BlockingQueue;

/** Écoute le réseau et dépose chaque message reçu dans la file. */
public class ReceiverThread extends Thread {
    private final NetworkServer server;

    public ReceiverThread(int port, BlockingQueue<Message> inbox) throws IOException {
        super("receiver");
        this.server = new NetworkServer(port, line -> {
            try {
                inbox.add(Message.decode(line)); // file non bornée : ne bloque pas
            } catch (IllegalArgumentException e) {
                System.err.println(e.getMessage());
            }
        });
    }

    @Override
    public void run() {
        server.run(); // boucle d'écoute écrite en semaine 1
    }

    public void shutdown() throws IOException {
        server.stop();
    }
}
