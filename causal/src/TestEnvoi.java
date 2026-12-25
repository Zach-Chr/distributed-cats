import java.util.concurrent.*;

/** Test automatique : un message envoyé doit arriver intact. */
public class TestEnvoi {
    public static void main(String[] args) throws Exception {
        BlockingQueue<String> received = new LinkedBlockingQueue<>();
        NetworkServer server = new NetworkServer(6000, received::add);
        new Thread(server).start();

        boolean sent = NetworkClient.sendTo(new Node(9, "localhost", 6000), "bonjour");
        String msg = received.poll(2, TimeUnit.SECONDS);
        server.stop();

        boolean ok = sent && "bonjour".equals(msg);
        System.out.println(ok ? "TEST OK" : "TEST ECHEC");
        if (!ok) System.exit(1);
    }
}
