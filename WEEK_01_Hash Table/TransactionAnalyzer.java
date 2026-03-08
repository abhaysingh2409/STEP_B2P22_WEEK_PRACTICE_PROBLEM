import java.util.*;

class Transaction {

    int id;
    int amount;
    String merchant;
    String account;

    public Transaction(int id, int amount, String merchant, String account) {
        this.id = id;
        this.amount = amount;
        this.merchant = merchant;
        this.account = account;
    }
}

public class TransactionAnalyzer {

    List<Transaction> transactions = new ArrayList<>();

    public void addTransaction(int id, int amount, String merchant, String account) {
        transactions.add(new Transaction(id, amount, merchant, account));
    }

    // Classic Two-Sum
    public void findTwoSum(int target) {

        HashMap<Integer, Transaction> map = new HashMap<>();

        for (Transaction t : transactions) {

            int complement = target - t.amount;

            if (map.containsKey(complement)) {

                Transaction other = map.get(complement);

                System.out.println("Two Sum Found: "
                        + other.id + " + " + t.id +
                        " = " + target);

                return;
            }

            map.put(t.amount, t);
        }

        System.out.println("No Two-Sum pair found.");
    }

    // Duplicate detection
    public void detectDuplicates() {

        HashMap<String, List<Transaction>> map = new HashMap<>();

        for (Transaction t : transactions) {

            String key = t.amount + "-" + t.merchant;

            map.putIfAbsent(key, new ArrayList<>());

            map.get(key).add(t);
        }

        for (String key : map.keySet()) {

            List<Transaction> list = map.get(key);

            if (list.size() > 1) {

                System.out.println("Duplicate transactions:");

                for (Transaction t : list) {
                    System.out.println("ID: " + t.id +
                            " Amount: " + t.amount +
                            " Merchant: " + t.merchant +
                            " Account: " + t.account);
                }
            }
        }
    }

    // K-Sum (simple version for 3 transactions)
    public void findThreeSum(int target) {

        int n = transactions.size();

        for (int i = 0; i < n; i++) {

            HashMap<Integer, Integer> map = new HashMap<>();

            int newTarget = target - transactions.get(i).amount;

            for (int j = i + 1; j < n; j++) {

                int complement = newTarget - transactions.get(j).amount;

                if (map.containsKey(complement)) {

                    System.out.println("Three Sum Found: "
                            + transactions.get(i).id + ", "
                            + transactions.get(j).id + ", "
                            + transactions.get(map.get(complement)).id);

                    return;
                }

                map.put(transactions.get(j).amount, j);
            }
        }

        System.out.println("No Three-Sum found.");
    }

    public static void main(String[] args) {

        TransactionAnalyzer analyzer = new TransactionAnalyzer();

        analyzer.addTransaction(1, 500, "StoreA", "acc1");
        analyzer.addTransaction(2, 300, "StoreB", "acc2");
        analyzer.addTransaction(3, 200, "StoreC", "acc3");
        analyzer.addTransaction(4, 500, "StoreA", "acc4");

        analyzer.findTwoSum(500);

        analyzer.detectDuplicates();

        analyzer.findThreeSum(1000);
    }
}