import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        UsernameChecker checker = new UsernameChecker();
        UsernameSuggester suggester = new UsernameSuggester();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter username to check:");

        String username = scanner.nextLine();

        boolean available = checker.checkAvailability(username);

        if (available) {

            System.out.println("Username is available!");

        } else {

            System.out.println("Username already taken.");

            List<String> suggestions =
                    suggester.suggestAlternatives(username, checker);

            System.out.println("Suggested usernames:");

            for (String s : suggestions) {
                System.out.println(s);
            }
        }

        System.out.println("Most attempted username:");
        System.out.println(checker.getMostAttempted());
    }
}