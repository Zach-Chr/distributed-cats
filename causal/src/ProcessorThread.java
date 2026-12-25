import java.util.concurrent.BlockingQueue;
import java.util.function.Consumer;

/** Retire les messages de la file, un par un, et les traite. */
public class ProcessorThread extends Thread {
    private final BlockingQueue<Message> inbox;
    private final Consumer<Message> onDeliver;

    public ProcessorThread(BlockingQueue<Message> inbox, Consumer<Message> onDeliver) {
        super("processor");
        this.inbox = inbox;
        this.onDeliver = onDeliver;
    }

    @Override
    public void run() {
        try {
            while (!isInterrupted()) {
                Message msg = inbox.take(); // attend si la file est vide
                onDeliver.accept(msg);      // semaine 4 : vérifier la causalité ici
            }
        } catch (InterruptedException e) {
            // arrêt demandé : on sort de la boucle
        }
    }
}
