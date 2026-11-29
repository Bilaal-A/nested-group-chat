import javax.swing.*;
import java.awt.*;

public class ThreadsPanel extends JPanel {
    GUIWindow window;

    public ThreadsPanel(GUIWindow window) {
        this.window = window;
        setLayout(new BorderLayout());

        JButton chatButton = new JButton("Back To Main Chat");
        chatButton.addActionListener(e -> {
            window.showPage("chat");
        });

        add(chatButton, BorderLayout.NORTH);
    }
}
