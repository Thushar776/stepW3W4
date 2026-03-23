import java.util.*;

public class TransactionAudit {

    static class Transaction {
        String id;
        double fee;
        String timestamp;
        public Transaction(String id, double fee, String timestamp) {
            this.id = id;
            this.fee = fee;
            this.timestamp = timestamp;
        }
        public String toString() {
            return id + ":" + fee + "@" + timestamp;
        }
    }

    public static void bubbleSortFees(List<Transaction> transactions) {
        int n = transactions.size(), swaps = 0, passes = 0;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (transactions.get(j).fee > transactions.get(j + 1).fee) {
                    Collections.swap(transactions, j, j + 1);
                    swaps++; swapped = true;
                }
            }
            passes++;
            if (!swapped) break;
        }
        System.out.println("BubbleSort: " + transactions + " // " + passes + " passes, " + swaps + " swaps");
    }

    public static void insertionSortFeeTimestamp(List<Transaction> transactions) {
        for (int i = 1; i < transactions.size(); i++) {
            Transaction key = transactions.get(i);
            int j = i - 1;
            while (j >= 0) {
                boolean shift = false;
                Transaction t = transactions.get(j);
                if (t.fee > key.fee) shift = true;
                else if (t.fee == key.fee && t.timestamp.compareTo(key.timestamp) > 0) shift = true;
                if (shift) { transactions.set(j + 1, transactions.get(j)); j--; }
                else break;
            }
            transactions.set(j + 1, key);
        }
        System.out.println("InsertionSort: " + transactions);
    }

    public static void flagHighFeeOutliers(List<Transaction> transactions) {
        List<Transaction> outliers = new ArrayList<>();
        for (Transaction t : transactions) if (t.fee > 50.0) outliers.add(t);
        System.out.println("High-fee outliers: " + (outliers.isEmpty() ? "none" : outliers));
    }

    public static void main(String[] args) {
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction("id1", 10.5, "10:00"));
        transactions.add(new Transaction("id2", 25.0, "09:30"));
        transactions.add(new Transaction("id3", 5.0, "10:15"));
        transactions.add(new Transaction("id4", 75.0, "11:00"));

        int batchSize = transactions.size();

        if (batchSize <= 100) bubbleSortFees(new ArrayList<>(transactions));
        else if (batchSize <= 1000) insertionSortFeeTimestamp(new ArrayList<>(transactions));
        else {
            transactions.sort(Comparator.comparingDouble((Transaction t) -> t.fee)
                    .thenComparing(t -> t.timestamp));
            System.out.println("Large batch sorted: " + transactions);
        }

        flagHighFeeOutliers(transactions);
    }
}