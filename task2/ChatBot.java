import java.util.HashMap;

public class ChatBot {

    private HashMap<String, String> responses;

    public ChatBot() {
        responses = new HashMap<>();

        // Training the bot (FAQs)
        responses.put("hi", "Hello! How can I help you?");
        responses.put("hello", "Hi there! 😊");
        responses.put("how are you", "I'm doing great! Thanks for asking.");
        responses.put("your name", "I'm a Java ChatBot 🤖");
        responses.put("java", "Java is a powerful object-oriented programming language.");
        responses.put("help", "Sure! Ask me anything related to Java or programming.");
        responses.put("bye", "Goodbye! Have a great day 👋");
    }

    // NLP-based response logic
    public String getResponse(String userInput) {
        userInput = userInput.toLowerCase();

        for (String key : responses.keySet()) {
            if (userInput.contains(key)) {
                return responses.get(key);
            }
        }
        return "Sorry, I didn't understand that. Can you rephrase?";
    }
}
