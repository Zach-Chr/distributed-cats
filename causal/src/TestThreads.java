import java.util.concurrent.*;

/** Test : un message traverse réseau -> file -> thread de traitement. */
public class TestThreads {
    public static void main(String[] args) throws Exception {
        BlockingQueue<Message> inbox = new LinkedBlockingQueue<>();
        BlockingQueue<Message> delivered = new LinkedBlockingQueue<>();
        ReceiverThread receiver = new ReceiverThread(6001, inbox);
        ProcessorThread processor = new ProcessorThread(inbox, delivered::add);
        receiver.start();
        processor.start();

        Message sent = new Message(1, new int[]{0, 1, 0}, "salut | ça va ?");
        NetworkClient.sendTo(new Node(9, "localhost", 6001), sent.encode());
        Message got = delivered.poll(2, TimeUnit.SECONDS);

        receiver.shutdown();
        processor.interrupt();

        boolean ok = got != null && got.encode().equals(sent.encode());
        System.out.println(ok ? "TEST OK" : "TEST ECHEC");
        if (!ok) System.exit(1);
    }
}
