import java.util.ArrayList;
import java.util.List;

public class UsernameSuggester {

    public List<String> suggestAlternatives(String username, UsernameChecker checker) {

        List<String> suggestions = new ArrayList<>();

        // Append numbers
        for (int i = 1; i <= 5; i++) {

            String suggestion = username + i;

            if (checker.checkAvailability(suggestion)) {
                suggestions.add(suggestion);
            }
        }

        // Replace underscore with dot
        String alt = username.replace("_", ".");

        if (checker.checkAvailability(alt)) {
            suggestions.add(alt);
        }

        return suggestions;
    }
}