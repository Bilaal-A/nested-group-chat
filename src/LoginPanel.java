import com.google.gson.Gson;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;

/*
This class serves as the JPanel for the login page. It really just asks for the user's username and password before letting them
access the real part of the program. The security here is mostly just for show of concept. The main focus of this project
is supposed to be the threads so the security login stuff is very lax.
 */

public class LoginPanel extends JPanel {
    private final Gson gson = new Gson();
    HashMap<String, String> loginKeys = new HashMap<>();

    public LoginPanel(GUIWindow window) {
        loadLoginKeys();
        JLabel nameLabel = new JLabel("Enter username:");
        JTextField nameField = new JTextField(10);
        JLabel passwordLabel = new JLabel("Enter/set password:");
        JTextField passwordField = new JTextField(10);
        JButton loginButton = new JButton("Login");

        loginButton.addActionListener(e -> {
            if (clearToProceed(nameField.getText().strip(), passwordField.getText().strip())) {
                window.getOperator().setUsername(nameField.getText().strip());
                window.showPage("chat");
            } else {
                passwordLabel.setText("Password is incorrect");
            }

        });

        add(nameLabel);
        add(nameField);
        add(passwordLabel);
        add(passwordField);
        add(loginButton);
    }

    //This method reads the JSON file that stores the login information. It saves the info as a hashmap. I thought a hashmap
    //would be the best way to save login credentials because it is essentially paring the two Strings together.
    private void loadLoginKeys() {
        try (BufferedReader reader = new BufferedReader(new FileReader("src/data/login-keys.json1"))) {
            String line = reader.readLine();
            while (line != null) {
                Packet p = gson.fromJson(line, Packet.class);
                loginKeys.put(p.getSender().strip(), p.getMessage().strip());
                line = reader.readLine();
            }
        } catch (IOException e) {

        }
    }

    //This method pairs a new username and password, saving it to the JSON.
    public void writeNewLoginKey(String username, String password) {
        Packet packet = new Packet(username, password);
        try (FileWriter writer = new FileWriter("src/data/login-keys.json1", true)) {
            writer.write(gson.toJson(packet) + "\n");
            loginKeys.put(username.strip(), password.strip());
        } catch (IOException e) {

        }
    }

    /*
    This method determines if the login information the user has provided is good.
    If the username was not yet recorded, it records it and pairs it with the provided password.
    If the username does exist, it checks if the paired password is the same as the password provided by the user.
    This is meant to be a very simple login system, since the main focus of the project is the thread feature, not the security.
     */
    public boolean clearToProceed(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) {
            return false;
        }
        if (!loginKeys.containsKey(username)) {
            writeNewLoginKey(username, password);
            return true;
        } else if (loginKeys.get(username).equals(password)) {
            return true;
        }
        return false;
    }


}
