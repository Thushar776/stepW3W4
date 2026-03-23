import java.util.*;

public class AccountIDLookup {

    // Linear search first occurrence
    public static int linearFirst(String[] logs, String target) {
        int comparisons = 0;
        for (int i = 0; i < logs.length; i++) {
            comparisons++;
            if (logs[i].equals(target)) {
                System.out.println("Linear first '" + target + "': index " + i + " (" + comparisons + " comparisons)");
                return i;
            }
        }
        System.out.println("Linear first '" + target + "': not found (" + comparisons + " comparisons)");
        return -1;
    }

    // Linear search last occurrence
    public static int linearLast(String[] logs, String target) {
        int comparisons = 0;
        for (int i = logs.length - 1; i >= 0; i--) {
            comparisons++;
            if (logs[i].equals(target)) {
                System.out.println("Linear last '" + target + "': index " + i + " (" + comparisons + " comparisons)");
                return i;
            }
        }
        System.out.println("Linear last '" + target + "': not found (" + comparisons + " comparisons)");
        return -1;
    }

    // Binary search exact match (returns first index)
    public static int binarySearch(String[] sortedLogs, String target) {
        int low = 0, high = sortedLogs.length - 1, comparisons = 0;
        int firstIndex = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            comparisons++;
            int cmp = sortedLogs[mid].compareTo(target);
            if (cmp == 0) {
                firstIndex = mid;
                high = mid - 1; // continue left for first occurrence
            } else if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }

        if (firstIndex == -1) {
            System.out.println("Binary '" + target + "': not found (" + comparisons + " comparisons)");
            return -1;
        }

        // Count total occurrences
        int count = 1;
        int i = firstIndex + 1;
        while (i < sortedLogs.length && sortedLogs[i].equals(target)) { count++; i++; }
        System.out.println("Binary '" + target + "': index " + firstIndex + " (" + comparisons + " comparisons), count=" + count);
        return firstIndex;
    }

    public static void main(String[] args) {
        String[] logs = {"accB", "accA", "accB", "accC"};
        String target = "accB";

        linearFirst(logs, target);
        linearLast(logs, target);

        String[] sortedLogs = Arrays.copyOf(logs, logs.length);
        Arrays.sort(sortedLogs); // required for binary search
        System.out.println("Sorted logs: " + Arrays.toString(sortedLogs));

        binarySearch(sortedLogs, target);
    }
}