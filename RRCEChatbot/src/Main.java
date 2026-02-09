import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        RuleBasedBot ruleBot = new RuleBasedBot();
        RetrievalBot retrievalBot = new RetrievalBot();

        System.out.println("RRCE College Chatbot");
        System.out.println("Type 'exit' to quit.");

        while (true) {
            System.out.print("You: ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            String reply = ruleBot.getResponse(input);

            if (reply == null) {
                reply = retrievalBot.getResponse(input);
            }

            if (reply != null) {
                System.out.println("Bot: " + reply);
            } else {
                System.out.println("Bot: Sorry, I couldn't find relevant information. Please visit the RRCE website.");
            }
        }
    }
}
