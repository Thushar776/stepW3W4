import java.util.*;

public class PortfolioReturnSorting {

    static class Asset {
        String name;
        double returnRate; // in %
        double volatility;

        public Asset(String name, double returnRate, double volatility) {
            this.name = name;
            this.returnRate = returnRate;
            this.volatility = volatility;
        }

        public String toString() {
            return name + ":" + returnRate + "%";
        }
    }

    // Merge Sort ascending by returnRate (stable)
    public static void mergeSort(Asset[] assets, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(assets, left, mid);
        mergeSort(assets, mid + 1, right);
        merge(assets, left, mid, right);
    }

    private static void merge(Asset[] assets, int left, int mid, int right) {
        Asset[] temp = new Asset[right - left + 1];
        int i = left, j = mid + 1, k = 0;
        while (i <= mid && j <= right) {
            if (assets[i].returnRate <= assets[j].returnRate) temp[k++] = assets[i++];
            else temp[k++] = assets[j++];
        }
        while (i <= mid) temp[k++] = assets[i++];
        while (j <= right) temp[k++] = assets[j++];
        System.arraycopy(temp, 0, assets, left, temp.length);
    }

    // Quick Sort descending returnRate, ascending volatility
    public static void quickSortDesc(Asset[] assets, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(assets, low, high);
            quickSortDesc(assets, low, pivotIndex - 1);
            quickSortDesc(assets, pivotIndex + 1, high);
        }
    }

    private static int partition(Asset[] assets, int low, int high) {
        Asset pivot = assets[high]; // can implement median-of-3 if needed
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (assets[j].returnRate > pivot.returnRate ||
                    (assets[j].returnRate == pivot.returnRate && assets[j].volatility < pivot.volatility)) {
                i++;
                Asset temp = assets[i]; assets[i] = assets[j]; assets[j] = temp;
            }
        }
        Asset temp = assets[i + 1]; assets[i + 1] = assets[high]; assets[high] = temp;
        return i + 1;
    }

    public static void main(String[] args) {
        Asset[] assets = {
                new Asset("AAPL", 12.0, 0.25),
                new Asset("TSLA", 8.0, 0.35),
                new Asset("GOOG", 15.0, 0.20)
        };

        // Merge Sort ascending
        Asset[] mergeCopy = Arrays.copyOf(assets, assets.length);
        mergeSort(mergeCopy, 0, mergeCopy.length - 1);
        System.out.println("MergeSort ascending: " + Arrays.toString(mergeCopy));

        // Quick Sort descending returnRate, ascending volatility
        Asset[] quickCopy = Arrays.copyOf(assets, assets.length);
        quickSortDesc(quickCopy, 0, quickCopy.length - 1);
        System.out.println("QuickSort descending: " + Arrays.toString(quickCopy));
    }
}