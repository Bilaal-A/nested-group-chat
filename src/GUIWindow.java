import javax.swing.*;
import java.awt.*;

public class GUIWindow extends JFrame{
    private Operator operator;
    private final CardLayout cards = new CardLayout();
    private JPanel container = new JPanel(cards);

    //Windows
    private ChatPanel chatPanel = new ChatPanel(this);

    public GUIWindow(Operator operator) {
        this.operator = operator;

        container.add(new LoginPanel(this), "login");
        container.add(chatPanel, "chat");

        add(container);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(360, 640);
        showPage("login");
    }

    public void showPage(String name) {
        cards.show(container, name);
        chatPanel.refresh();
    }

    public Operator getOperator() {
        return operator;
    }
}
