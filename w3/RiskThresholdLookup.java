import java.util.*;

public class RiskThresholdLookup {

    // Linear search for exact threshold in unsorted array
    public static void linearSearch(int[] risks, int threshold) {
        int comparisons = 0;
        for (int i = 0; i < risks.length; i++) {
            comparisons++;
            if (risks[i] == threshold) {
                System.out.println("Linear threshold=" + threshold + ": found at index " + i + " (" + comparisons + " comparisons)");
                return;
            }
        }
        System.out.println("Linear threshold=" + threshold + ": not found (" + comparisons + " comparisons)");
    }

    // Binary search floor (largest ≤ target) and ceiling (smallest ≥ target)
    public static void binaryFloorCeiling(int[] sortedRisks, int target) {
        int low = 0, high = sortedRisks.length - 1;
        int comparisons = 0;
        Integer floor = null, ceiling = null;

        // Floor
        low = 0; high = sortedRisks.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            comparisons++;
            if (sortedRisks[mid] <= target) {
                floor = sortedRisks[mid];
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        // Ceiling
        low = 0; high = sortedRisks.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            comparisons++;
            if (sortedRisks[mid] >= target) {
                ceiling = sortedRisks[mid];
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        System.out.println("Binary floor(" + target + ")=" + (floor != null ? floor : "none") +
                ", ceiling=" + (ceiling != null ? ceiling : "none") +
                " (" + comparisons + " comparisons)");
    }

    public static void main(String[] args) {
        int[] risks = {10, 25, 50, 100};
        int threshold = 30;

        // Linear search
        linearSearch(risks, threshold);

        // Binary search floor/ceiling (requires sorted array)
        Arrays.sort(risks); // ensure sorted
        System.out.println("Sorted risks: " + Arrays.toString(risks));
        binaryFloorCeiling(risks, threshold);
    }
}