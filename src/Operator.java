import com.google.gson.Gson;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Operator {
    private final Gson gson = new Gson();
    private static final String FILENAME = "src/message-history.json1";

    private String username;
    private ArrayList<Packet> pastMessages;

    public void run() {
        SwingUtilities.invokeLater(() -> {
            GUIWindow gw = new GUIWindow(this);
            gw.setVisible(true);
        });
    }

    private void writeAMessage(String sender, String message) {
        Packet packet = new Packet(sender, message);
        try (FileWriter writer = new FileWriter(FILENAME, true)) {
            writer.write(gson.toJson(packet) + "\n");
            addPacketToPastMessages(packet);
        } catch (IOException e) {
            IO.println("Something went wrong with writing a message.\n" + e);
        }
    }

    private void addPacketToPastMessages(Packet p) {
        if (pastMessages != null && p != null) {
            pastMessages.add(p);
        }
    }

    private ArrayList<Packet> allPastMessages() {
        ArrayList<Packet> pastMessages = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILENAME))) {
            String line = reader.readLine();
            while (line != null) {
                pastMessages.add(gson.fromJson(line, Packet.class));
                line = reader.readLine();
            }
        } catch (IOException e) {
            IO.println("Something went wrong with reading past messages.\n" + e);
        }
        return pastMessages;
    }

    private void printGroupChat() {
        IO.println("===== THE GROUP CHAT =====\n");
        for (Packet message : pastMessages) {
            IO.println(message.formattedMessage() + "\n");
        }
        IO.println("============================");
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}
