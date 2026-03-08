import java.util.*;

public class PlagiarismDetector {

    // n-gram -> list of documents
    HashMap<String, Set<String>> ngramIndex = new HashMap<>();

    int N = 5; // 5-gram

    // Extract n-grams
    public List<String> extractNGrams(String text) {

        List<String> ngrams = new ArrayList<>();

        String[] words = text.split("\\s+");

        for (int i = 0; i <= words.length - N; i++) {

            StringBuilder gram = new StringBuilder();

            for (int j = 0; j < N; j++) {
                gram.append(words[i + j]).append(" ");
            }

            ngrams.add(gram.toString().trim());
        }

        return ngrams;
    }

    // Store document
    public void addDocument(String docId, String text) {

        List<String> ngrams = extractNGrams(text);

        for (String gram : ngrams) {

            ngramIndex.putIfAbsent(gram, new HashSet<>());

            ngramIndex.get(gram).add(docId);
        }
    }

    // Compare documents
    public void analyzeDocument(String docId, String text) {

        List<String> ngrams = extractNGrams(text);

        HashMap<String, Integer> matchCount = new HashMap<>();

        for (String gram : ngrams) {

            if (ngramIndex.containsKey(gram)) {

                for (String otherDoc : ngramIndex.get(gram)) {

                    if (!otherDoc.equals(docId)) {

                        matchCount.put(otherDoc,
                                matchCount.getOrDefault(otherDoc, 0) + 1);
                    }
                }
            }
        }

        System.out.println("Extracted " + ngrams.size() + " n-grams");

        for (String doc : matchCount.keySet()) {

            int matches = matchCount.get(doc);

            double similarity =
                    (matches * 100.0) / ngrams.size();

            System.out.println("Matches with " + doc + ": "
                    + matches + " n-grams");

            System.out.println("Similarity: "
                    + String.format("%.2f", similarity) + "%");

            if (similarity > 60) {
                System.out.println("PLAGIARISM DETECTED");
            }
        }
    }

    public static void main(String[] args) {

        PlagiarismDetector detector = new PlagiarismDetector();

        String essay1 =
                "machine learning is a branch of artificial intelligence "
              + "that allows computers to learn from data";

        String essay2 =
                "machine learning is a branch of artificial intelligence "
              + "that enables computers to learn patterns";

        detector.addDocument("essay_1", essay1);

        detector.analyzeDocument("essay_2", essay2);
    }
}