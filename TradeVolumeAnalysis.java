import java.util.*;

public class TradeVolumeAnalysis {

    static class Trade {
        String id;
        int volume;
        public Trade(String id, int volume) {
            this.id = id;
            this.volume = volume;
        }
        public String toString() {
            return id + ":" + volume;
        }
    }

    // Merge Sort ascending
    public static void mergeSort(Trade[] trades, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(trades, left, mid);
        mergeSort(trades, mid + 1, right);
        merge(trades, left, mid, right);
    }

    private static void merge(Trade[] trades, int left, int mid, int right) {
        Trade[] temp = new Trade[right - left + 1];
        int i = left, j = mid + 1, k = 0;
        while (i <= mid && j <= right) {
            if (trades[i].volume <= trades[j].volume) temp[k++] = trades[i++];
            else temp[k++] = trades[j++];
        }
        while (i <= mid) temp[k++] = trades[i++];
        while (j <= right) temp[k++] = trades[j++];
        System.arraycopy(temp, 0, trades, left, temp.length);
    }

    // Quick Sort descending (in-place)
    public static void quickSortDesc(Trade[] trades, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(trades, low, high);
            quickSortDesc(trades, low, pivotIndex - 1);
            quickSortDesc(trades, pivotIndex + 1, high);
        }
    }

    private static int partition(Trade[] trades, int low, int high) {
        Trade pivot = trades[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (trades[j].volume >= pivot.volume) { // Descending
                i++;
                Trade temp = trades[i]; trades[i] = trades[j]; trades[j] = temp;
            }
        }
        Trade temp = trades[i + 1]; trades[i + 1] = trades[high]; trades[high] = temp;
        return i + 1;
    }

    // Merge two sorted trade arrays (ascending)
    public static Trade[] mergeTwoSorted(Trade[] t1, Trade[] t2) {
        Trade[] merged = new Trade[t1.length + t2.length];
        int i = 0, j = 0, k = 0;
        while (i < t1.length && j < t2.length) {
            if (t1[i].volume <= t2[j].volume) merged[k++] = t1[i++];
            else merged[k++] = t2[j++];
        }
        while (i < t1.length) merged[k++] = t1[i++];
        while (j < t2.length) merged[k++] = t2[j++];
        return merged;
    }

    // Compute total volume
    public static long totalVolume(Trade[] trades) {
        long sum = 0;
        for (Trade t : trades) sum += t.volume;
        return sum;
    }

    public static void main(String[] args) {
        Trade[] morning = {
                new Trade("trade3", 500),
                new Trade("trade1", 100),
                new Trade("trade2", 300)
        };

        Trade[] afternoon = {
                new Trade("trade6", 400),
                new Trade("trade4", 200),
                new Trade("trade5", 150)
        };

        // MergeSort ascending
        mergeSort(morning, 0, morning.length - 1);
        System.out.println("MergeSort morning: " + Arrays.toString(morning));

        // QuickSort descending
        quickSortDesc(afternoon, 0, afternoon.length - 1);
        System.out.println("QuickSort afternoon (desc): " + Arrays.toString(afternoon));

        // Merge morning + afternoon sorted ascending
        Trade[] merged = mergeTwoSorted(morning, afternoon);
        System.out.println("Merged morning+afternoon: " + Arrays.toString(merged));

        // Total volume
        System.out.println("Total volume: " + totalVolume(merged));
    }
}PortfolioReturnSorting
        AccountIDLookup