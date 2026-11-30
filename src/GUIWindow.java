import javax.swing.*;
import java.awt.*;

/*
This class serves as a sort of controller-class for all the different JPanels. I did this to imitate going to different pages
when you go between the main chat, login panel, and the threads.
 */

public class GUIWindow extends JFrame{
    private Operator operator;
    private final CardLayout cards = new CardLayout();   //This CardLayout is meant to display only 1 panel at a time, instead of layouts like BorderLayout which display multiple things at once
    private JPanel container = new JPanel(cards);

    //The different "pages" of the program. They are just panels that appear and disappear based on which one is needed.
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
        setSize(450, 800);
        showPage("login");
    }

    //This method switches which page/window is being shown. It's essential for that "different pages" feel. This would be easier than calling setVisible on every panel all the time.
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
