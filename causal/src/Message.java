import java.util.Arrays;
import java.util.stream.Collectors;

/** Message échangé entre les nœuds. vc (vector clock) servira en semaine 3. */
public record Message(int sender, int[] vc, String payload) {

    /** Transforme le message en une ligne de texte : sender|vc0,vc1,vc2|payload */
    public String encode() {
        String clock = Arrays.stream(vc)
                .mapToObj(String::valueOf)
                .collect(Collectors.joining(","));
        return sender + "|" + clock + "|" + payload;
    }

    /** Opération inverse de encode(). */
    public static Message decode(String line) {
        String[] parts = line.split("\\|", 3); // le payload peut contenir des |
        if (parts.length != 3) {
            throw new IllegalArgumentException("Message mal formé : " + line);
        }
        int[] vc = Arrays.stream(parts[1].split(","))
                .mapToInt(Integer::parseInt)
                .toArray();
        return new Message(Integer.parseInt(parts[0]), vc, parts[2]);
    }
}
