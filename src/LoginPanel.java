import javax.swing.*;

public class LoginPanel extends JPanel {

    public LoginPanel(GUIWindow window) {
        JLabel instructions = new JLabel("Enter username:");
        JTextField nameField = new JTextField(10);
        JButton loginButton = new JButton("Login");

        loginButton.addActionListener(e -> {
            window.getOperator().setUsername(nameField.getText().strip());
            window.showPage("chat");
        });

        add(instructions);
        add(nameField);
        add(loginButton);
    }
}
