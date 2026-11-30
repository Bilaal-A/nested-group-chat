import javax.swing.*;
import java.awt.*;

public class GUIWindow extends JFrame{
    private Operator operator;
    private final CardLayout cards = new CardLayout();
    private JPanel container = new JPanel(cards);

    //Windows
    private LoginPanel loginPanel = new LoginPanel(this);
    private ChatPanel chatPanel = new ChatPanel(this);
    private ThreadPanel threadPanel = new ThreadPanel(this);

    public GUIWindow(Operator operator) {
        this.operator = operator;

        container.add(loginPanel, "login");
        container.add(chatPanel, "chat");
        container.add(threadPanel, "thread");

        add(container);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(360, 640);
        showPage("login");
    }

    public void showPage(String name) {
        cards.show(container, name);

        switch (name) {
            case ("chat"):
                chatPanel.refresh();
                break;
            case ("thread"):
                threadPanel.refresh();
                break;
        }
    }

    public Operator getOperator() {
        return operator;
    }
}
