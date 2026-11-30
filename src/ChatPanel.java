import javax.swing.*;
import java.awt.*;

/*
This class serves as a JPanel for the Chat window.
 */

public class ChatPanel extends JPanel {
    private GUIWindow window;
    private final JTextArea messages = new JTextArea();
    private JTextField messageField;

    public ChatPanel(GUIWindow window) {
        this.window = window;

        setLayout(new BorderLayout());

        messages.setEditable(false);
        messages.setLineWrap(true);
        messages.setWrapStyleWord(true);

        JPanel miniPanel = new JPanel();
        messageField = new JTextField("", 20);   //This is where all the past messages are displayed.
        JButton sendButton = new JButton("Send");
        miniPanel.add(messageField);
        miniPanel.add(sendButton);

        JButton threadsButton = new JButton("View Threads");

        //When the threads button is clicked, it shows the threads page.
        threadsButton.addActionListener(e -> {
            window.showPage("thread");
        });

        //When the send button is clicked, it sends the message to the JSON, then refreshes the page so that the message is now displayed
        sendButton.addActionListener(e -> {
            String text = messageField.getText();
            if (!text.isEmpty()) {
                window.getOperator().writeAMessage(
                        window.getOperator().getUsername(),
                        messageField.getText().strip()
                );
                refresh();
            }
        });

        add(new JScrollPane(messages), BorderLayout.CENTER);
        add(miniPanel, BorderLayout.SOUTH);
        add(threadsButton, BorderLayout.NORTH);
    }

    //This method updates the messages display to show all the messages in the JSON. It also clears the previous text from the input field.
    public void refresh() {
        messages.setText(window.getOperator().formattedHistory());
        messageField.setText("");
    }
}
