import com.google.gson.Gson;

import java.io.*;
import java.util.ArrayList;

/*
This class is for the Thread system, recording all the important information about each thread.
Instead of providing links or saving a list of buttons for the threads, I decided to do this simpler "next thread, previous thread" button setup.
My JSON system is only good for saving Strings whereas trying to save and reload buttons after each run of the program would be a lot more difficult,
especially on swing. If I were to really use links or saved buttons, I would probably use HTML instead.
 */

public class ChatThread {
    private final String FILENAME;
    private ArrayList<Packet> pastMessages;
    private final Gson gson = new Gson();

    public ChatThread(String creator, String message, String filename) {
        this.FILENAME = filename;
        this.pastMessages = new ArrayList<>();

        File file = new File(filename);
        File folder = file.getParentFile();
        if (folder != null) {
            folder.mkdirs();
        }

        if (file.exists() && file.length() > 0) {
            fillPastReplies();
        } else {
            writeAReply(creator, message);
        }
    }

    public ChatThread(String filename) {
        this.FILENAME = filename;
        this.pastMessages = new ArrayList<>();
        fillPastReplies();
    }

    //This method writes a new reply for the thread, storing it in the corresponding JSON.
    public void writeAReply(String sender, String message) {
        Packet packet = new Packet(sender, message);
        try (FileWriter writer = new FileWriter(FILENAME, true)) {
            writer.write(gson.toJson(packet) + "\n");
            pastMessages.add(packet);
        } catch (IOException e) {
            IO.println("Something went wrong with writing a message.\n" + e);
        }
    }

    //This method fills the pastMessages arraylist with all the previous replies.
    public void fillPastReplies() {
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
        this.pastMessages = pastMessages;
    }

    public ArrayList<Packet> getPastMessages() {
        return pastMessages;
    }
}
