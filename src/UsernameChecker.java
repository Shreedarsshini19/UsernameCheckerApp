import java.util.*;
public class UsernameChecker {
    private Set<String> usernames;
    private Map<String, Integer> attempts;
    public UsernameChecker() {
        usernames = new HashSet<>();
        attempts = new HashMap<>();
    }
    public void register(String username) {
        usernames.add(username);
    }
    public boolean checkAvailability(String username) {
        attempts.put(username, attempts.getOrDefault(username, 0) + 1);
        return !usernames.contains(username);
    }
    public List<String> suggestAlternatives(String username) {
        List<String> suggestions = new ArrayList<>();
        int counter = 1;
        while (suggestions.size() < 3) {
            String suggestion = username + counter;
            if (!usernames.contains(suggestion)) {
                suggestions.add(suggestion);
            }
            counter++;
        }
        String dotVersion = username.replace("_", ".");
        if (!usernames.contains(dotVersion) && suggestions.size() < 3) {
            suggestions.add(dotVersion);
        }
        return suggestions;
    }
    public String getMostAttempted() {
        String mostAttempted = null;
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : attempts.entrySet()) {
            if (entry.getValue() > maxCount) {
                mostAttempted = entry.getKey();
                maxCount = entry.getValue();
            }
        }
        return mostAttempted;
    }
    public static void main(String[] args) {
        UsernameChecker checker = new UsernameChecker();
        checker.register("john_doe");
        checker.register("admin");
        System.out.println(checker.checkAvailability("john_doe"));
        System.out.println(checker.checkAvailability("jane_smith"));
        System.out.println(checker.suggestAlternatives("john_doe"));
        checker.checkAvailability("admin");
        checker.checkAvailability("admin");
        checker.checkAvailability("john_doe");
        System.out.println("Most attempted: " + checker.getMostAttempted());
    }
}