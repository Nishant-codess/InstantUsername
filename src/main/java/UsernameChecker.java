import java.util.HashMap;
import java.util.Map;

public class UsernameChecker {

    // Stores username -> userId
    private HashMap<String, Integer> usernameMap;

    // Stores username -> attempt count
    private HashMap<String, Integer> attemptFrequency;

    public UsernameChecker() {

        usernameMap = new HashMap<>();
        attemptFrequency = new HashMap<>();

        // Preloaded usernames (simulate existing users)
        usernameMap.put("john_doe", 101);
        usernameMap.put("alice", 102);
        usernameMap.put("admin", 1);
    }

    // Check if username is available
    public boolean checkAvailability(String username) {

        // Increase attempt count
        attemptFrequency.put(username,
                attemptFrequency.getOrDefault(username, 0) + 1);

        // Return true if username not present
        return !usernameMap.containsKey(username);
    }

    // Register new username
    public void registerUsername(String username, int userId) {
        usernameMap.put(username, userId);
    }

    // Get most attempted username
    public String getMostAttempted() {

        String mostAttempted = "";
        int maxAttempts = 0;

        for (Map.Entry<String, Integer> entry : attemptFrequency.entrySet()) {

            if (entry.getValue() > maxAttempts) {

                maxAttempts = entry.getValue();
                mostAttempted = entry.getKey();
            }
        }

        return mostAttempted + " (" + maxAttempts + " attempts)";
    }
}