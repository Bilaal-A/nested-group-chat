/*
The packet class is used to record information on the json files. The packet takes a sender and their words to record their overall message.
 */

public class Packet {
    private String sender;
    private String message;

    public Packet(String sender, String message) {
        this.sender = sender;
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public String getSender() {
        return sender;
    }

    //This method returns the messages in a formatted way that makes them look nicer.
    public String formattedMessage() {
        String output = "";
        output += "<" + sender.toUpperCase() + ">\n";
        output += message;
        return output;
    }


}
