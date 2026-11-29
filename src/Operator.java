import com.google.gson.Gson;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.Buffer;
import java.util.ArrayList;

public class Operator {
    private final Gson gson = new Gson();
    private static final String FILENAME = "src/message-history.json1";

    private String username;

    public Operator() {

    }

    public void run() {
        writeAMessage("Charlie Chaplin", "this is the second message");

        ArrayList<Packet> pastMessages = allPastMessages();
        for (Packet p : pastMessages) {
            IO.println(p.formattedMessage() + "\n");
        }
    }

    public void writeAMessage(String sender, String message) {
        Packet packet = new Packet(sender, message);
        try (FileWriter writer = new FileWriter(FILENAME, true)) {
            writer.write(gson.toJson(packet) + "\n");
        } catch (IOException e) {
            IO.println("Something went wrong.\n" + e);
        }
    }

    public ArrayList<Packet> allPastMessages() {
        ArrayList<Packet> pastMessages = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILENAME))) {
            String line = reader.readLine();
            while (line != null) {
                pastMessages.add(gson.fromJson(line, Packet.class));
                line = reader.readLine();
            }
        } catch (IOException e) {
            IO.println("Something went wrong: " + e);
        }
        return pastMessages;
    }


}
