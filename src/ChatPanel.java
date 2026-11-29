import javax.swing.*;

public class ChatPanel extends JPanel {
    private GUIWindow window;
    private JLabel label;

    public ChatPanel(GUIWindow window) {
        this.window = window;
        label = new JLabel();
        add(label);
    }

    public void refresh() {
        label.setText(window.getOperator().getUsername());
    }
}
