import java.util.*;

public class AutocompleteSystem {

    HashMap<String, Integer> queryFrequency = new HashMap<>();

    public void updateFrequency(String query) {
        queryFrequency.put(query, queryFrequency.getOrDefault(query, 0) + 1);
    }

    public List<String> search(String prefix) {

        List<Map.Entry<String, Integer>> matches = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : queryFrequency.entrySet()) {

            if (entry.getKey().startsWith(prefix)) {
                matches.add(entry);
            }
        }

        matches.sort((a, b) -> b.getValue() - a.getValue());

        List<String> results = new ArrayList<>();

        int limit = Math.min(10, matches.size());

        for (int i = 0; i < limit; i++) {
            results.add(matches.get(i).getKey() + " (" + matches.get(i).getValue() + ")");
        }

        return results;
    }

    public static void main(String[] args) {

        AutocompleteSystem system = new AutocompleteSystem();

        system.updateFrequency("java tutorial");
        system.updateFrequency("javascript tutorial");
        system.updateFrequency("java download");
        system.updateFrequency("java tutorial");
        system.updateFrequency("java features");
        system.updateFrequency("java tutorial");

        List<String> suggestions = system.search("jav");

        System.out.println("Suggestions:");

        for (String s : suggestions) {
            System.out.println(s);
        }
    }
}