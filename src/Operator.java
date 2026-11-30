import com.google.gson.Gson;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/*
This class sort of runs the entire program, and provides the logic for the basic messaging system.
 */

public class Operator {
    private final Gson gson = new Gson();
    private static final String FILENAME = "src/data/message-history.json1";
    private static ArrayList<ChatThread> chatThreads;

    private String username;
    private ArrayList<Packet> pastMessages;

    //This is the method that starts everything. It starts up the GUI.
    public void run() {
        pastMessages = allPastMessages();
        SwingUtilities.invokeLater(() -> {
            GUIWindow gw = new GUIWindow(this);
            gw.setVisible(true);
        });
    }

    //This method writes a message and saves it in the message-history JSON
    public void writeAMessage(String sender, String message) {
        Packet packet = new Packet(sender, message);
        try (FileWriter writer = new FileWriter(FILENAME, true)) {
            writer.write(gson.toJson(packet) + "\n");
            addPacketToPastMessages(packet);
        } catch (IOException e) {
            IO.println("Something went wrong with writing a message.\n" + e);
        }
    }

    //This assists the method writeAMessage
    private void addPacketToPastMessages(Packet p) {
        if (pastMessages != null && p != null) {
            pastMessages.add(p);
        }
    }

    //This method puts all the messages recorded in the JSON into an arraylist. The constructor assigns it to an instance variable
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

    //This formats the entire message history and will be used to put it in the Chat Panel GUI.
    public String formattedHistory() {
        String output = "";
        for (Packet p : pastMessages) {
            output += p.formattedMessage() + "\n\n";
        }
        return output;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}
