import java.util.ArrayList;

public class Operator {
    private final String FILENAME = "src/history.txt";
    private ArrayList<Packet> packets;
    private String username;

    public Operator() {
        packets = new ArrayList<>();
    }

    public void run() {
        writeAMessage("Bilaal", "Hello");
        writeAMessage("John", "Hi Bilaal");

        for (Packet p : packets) {
            IO.println(p.formattedMessage());
            IO.println();
        }
    }

    private Packet writeAMessage(String sender, String message) {
        Packet packet = new Packet(sender, message);
        packets.add(packet);
        return packet;
    }


}
