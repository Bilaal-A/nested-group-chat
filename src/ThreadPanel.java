import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;

public class ThreadPanel extends JPanel {
    private GUIWindow window;
    private final ArrayList<ChatThread> threads = new ArrayList<>();
    int currentThread = -1;

    private JTextArea post;
    private JTextArea replies;
    private JTextField replyField;

    public ThreadPanel(GUIWindow window) {
        this.window = window;
        setLayout(new BorderLayout());

        JPanel topMenuPanel = new JPanel();
        JButton returnButton = new JButton("Return To Chat");
        JButton previousButton = new JButton("Previous");
        JButton nextButton = new JButton("Next");
        topMenuPanel.add(returnButton);
        topMenuPanel.add(previousButton);
        topMenuPanel.add(nextButton);

        JPanel middlePanel = new JPanel();
        middlePanel.setLayout(new BorderLayout());
        post = new JTextArea();
        replies = new JTextArea();
        post.setEditable(false);
        post.setLineWrap(true);
        post.setWrapStyleWord(true);
        replies.setEditable(false);
        replies.setLineWrap(true);
        replies.setWrapStyleWord(true);
        middlePanel.add(post, BorderLayout.NORTH);
        middlePanel.add(replies, BorderLayout.SOUTH);

        JPanel bottomMenuPanel = new JPanel();
        replyField = new JTextField(10);
        JButton sendReply = new JButton("Reply");
        JButton newThreadButton = new JButton("Create Thread");
        bottomMenuPanel.add(replyField);
        bottomMenuPanel.add(sendReply);
        bottomMenuPanel.add(newThreadButton);

        add(topMenuPanel, BorderLayout.NORTH);
        add(middlePanel, BorderLayout.CENTER);
        add(bottomMenuPanel, BorderLayout.SOUTH);

        returnButton.addActionListener(e -> {
            window.showPage("chat");
        });

        nextButton.addActionListener(e -> {
            if (threads == null) {
                currentThread = -1;
            } else if (currentThread + 1 < threads.size()) {
                currentThread++;
            }
            refresh();
        });

        previousButton.addActionListener(e -> {
            if (threads == null) {
                currentThread = -1;
            } else if (currentThread - 1 >= 0) {
                currentThread--;
            }
            refresh();
        });

        newThreadButton.addActionListener(e -> {
            String text = replyField.getText().strip();
            if (!text.isEmpty()) {
                threads.add(new ChatThread(window.getOperator().getUsername(),
                        text, threadFile(threads.size() + 1)));
                currentThread = threads.size() - 1;
                refresh();
            }
        });

        sendReply.addActionListener(e -> {
            String text = replyField.getText().strip();
            if (currentThread != -1 && !text.isEmpty()) {
                threads.get(currentThread).writeAReply(window.getOperator().getUsername(), text);
                refresh();
            }
        });

        loadThreads();
        refresh();
    }

    private String threadFile(int number) {
        return "src/data/thread" + number + ".json1";
    }

    private void loadThreads() {
        int number = 1;
        while (new File(threadFile(number)).exists()) {
            threads.add(new ChatThread(threadFile(number)));
            number++;
        }
        if (threads.isEmpty()) {
            currentThread = -1;
        } else {
            currentThread = 0;
        }
    }

    public void refresh() {

        if (currentThread == -1) {
            post.setText("No Threads Exist");
            replies.setText("");
            return;
        }

        //Switch Post
        String postText = threads.get(currentThread).getPastMessages().getFirst().formattedMessage();
        post.setText(postText);

        //Switch Replies
        String repliesText = "";
        ArrayList<Packet> pastMessages = threads.get(currentThread).getPastMessages();
        for (int i = 1; i < pastMessages.size(); i++) {
            repliesText += pastMessages.get(i).formattedMessage() + "\n\n";
        }
        replies.setText(repliesText);

        //Reset Text Field
        replyField.setText("");
    }
}
