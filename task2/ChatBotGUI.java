import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ChatBotGUI {

    private ChatBot bot;

    public ChatBotGUI() {
        bot = new ChatBot();

        JFrame frame = new JFrame("Java ChatBot");
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextArea chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);

        JTextField userInput = new JTextField();
        JButton sendButton = new JButton("Send");

        JScrollPane scrollPane = new JScrollPane(chatArea);

        sendButton.addActionListener(e -> {
            String input = userInput.getText();
            chatArea.append("You: " + input + "\n");

            String response = bot.getResponse(input);
            chatArea.append("Bot: " + response + "\n\n");

            userInput.setText("");
        });

        frame.setLayout(new BorderLayout());
        frame.add(scrollPane, BorderLayout.CENTER);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(userInput, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);

        frame.add(panel, BorderLayout.SOUTH);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new ChatBotGUI();
    }
}
