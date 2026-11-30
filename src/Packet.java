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

    public String formattedMessage() {
        String output = "";
        output += "<" + sender.toUpperCase() + ">\n";
        output += message;
        return output;
    }


}
