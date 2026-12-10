
import java.util.Scanner;
import java.util.ArrayList;

class Chatbot {

    Scanner sc = new Scanner(System.in);
    ArrayList<String> history = new ArrayList<>();

    void startChat() {

        System.out.println("\n================================");
        System.out.println("       JAVA AI CHATBOT");
        System.out.println("================================");

        System.out.println("Bot: Hello! Welcome to Java AI Chatbot.");
        System.out.println("Bot: Ask me about Java, Python, OOP and technology.");
        System.out.println("Bot: Type 'help' to see commands.");
        System.out.println("Bot: Type 'bye' to exit.");

        while (true) {

            System.out.print("\nYou: ");
            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Bot: Please enter a message.");
                continue;
            }

            String response = getResponse(input);

            history.add("You: " + input);
            history.add("Bot: " + response);

            System.out.println("Bot: " + response);

            if (input.equalsIgnoreCase("bye") ||
                input.equalsIgnoreCase("exit") ||
                input.equalsIgnoreCase("quit")) {
                break;
            }
        }

        System.out.println("\nBot: Thank you for chatting. Goodbye!");
        sc.close();
    }

    String getResponse(String input) {

        String message = input.toLowerCase().trim()
                .replaceAll("[^a-z0-9 ]", "");

        // Help command
        if (message.equals("help")) {
            return "Available topics: Java, Python, OOP, arrays, "
                 + "internships, programming, technology and jokes. "
                 + "You can also type 'history' to view your chat.";
        }

        // History command
        else if (message.equals("history")) {
            return getHistory();
        }

        // Greetings
        else if (message.equals("hi") ||
                 message.equals("hello") ||
                 message.equals("hey")) {
            return "Hello! How can I help you today?";
        }

        // Chatbot name
        else if (message.contains("your name")) {
            return "I am Java AI Chatbot, your virtual assistant.";
        }

        // How are you
        else if (message.contains("how are you")) {
            return "I am doing great! Thanks for asking.";
        }

        // Java
        else if (message.contains("java")) {
            return "Java is an object-oriented programming language "
                 + "used to develop web, desktop and mobile applications.";
        }

        // OOP
        else if (message.contains("oop") ||
                 message.contains("object oriented")) {
            return "OOP stands for Object-Oriented Programming. "
                 + "Its four main principles are Encapsulation, "
                 + "Inheritance, Polymorphism and Abstraction.";
        }

        // Python
        else if (message.contains("python")) {
            return "Python is a popular high-level programming "
                 + "language known for its simple syntax.";
        }

        // Arrays
        else if (message.contains("array")) {
            return "An array stores multiple values of the same "
                 + "data type in a single variable.";
        }

        // Internship
        else if (message.contains("internship")) {
            return "An internship provides practical experience "
                 + "and helps students improve their professional skills.";
        }

        // Programming
        else if (message.contains("programming")) {
            return "Programming is the process of writing instructions "
                 + "that tell a computer what to do.";
        }

        // Technology
        else if (message.contains("technology")) {
            return "Technology helps people solve problems and "
                 + "improve their daily lives.";
        }

        // Jokes
        else if (message.contains("joke")) {
            return "Why do programmers prefer dark mode? "
                 + "Because light attracts bugs!";
        }

        // Time
        else if (message.contains("time")) {
            return "You can check the current time on your computer.";
        }

        // Thanks
        else if (message.contains("thank")) {
            return "You're welcome! Happy to help.";
        }

        // Exit
        else if (message.equals("bye") ||
                 message.equals("exit") ||
                 message.equals("quit")) {
            return "Goodbye! Have a wonderful day.";
        }

        // Default response
        else {
            return "Sorry, I don't know the answer yet. "
                 + "Try typing 'help' to see what I can answer.";
        }
    }

    // Display conversation history
    String getHistory() {

        if (history.isEmpty()) {
            return "No conversation history available yet.";
        }

        StringBuilder result = new StringBuilder();
        result.append("Your conversation history:\n");

        for (String chat : history) {
            result.append(chat).append("\n");
        }

        return result.toString();
    }
}

public class AIChatbot {

    public static void main(String[] args) {

        Chatbot bot = new Chatbot();

        bot.startChat();
    }
}
