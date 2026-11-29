import javax.swing.*;
import java.awt.*;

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
        messageField = new JTextField("", 20);
        JButton sendButton = new JButton("Send");
        miniPanel.add(messageField);
        miniPanel.add(sendButton);

        sendButton.addActionListener(e -> {
            window.getOperator().writeAMessage(
                    window.getOperator().getUsername(),
                    messageField.getText().strip()
            );
            refresh();
        });

        add(new JScrollPane(messages), BorderLayout.CENTER);
        add(miniPanel, BorderLayout.SOUTH);
    }

    public void refresh() {
        messages.setText(window.getOperator().formattedHistory());
        messageField.setText("");
    }
}
