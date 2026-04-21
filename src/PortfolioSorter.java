import java.util.*;

class Asset {
    String ticker;
    double returnRate;
    double volatility;

    public Asset(String ticker, double returnRate, double volatility) {
        this.ticker = ticker;
        this.returnRate = returnRate;
        this.volatility = volatility;
    }

    @Override
    public String toString() {
        return String.format("[%s: %.1f%%, Vol: %.1f]", ticker, returnRate, volatility);
    }
}

public class PortfolioSorter {

    // Merge Sort: Stable sorting by Return Rate Ascending
    public static void mergeSort(Asset[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(Asset[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Asset[] L = new Asset[n1];
        Asset[] R = new Asset[n2];

        System.arraycopy(arr, left, L, 0, n1);
        System.arraycopy(arr, mid + 1, R, 0, n2);

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            // Stable comparison
            if (L[i].returnRate <= R[j].returnRate) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }

        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    // Quick Sort: Descending Return Rate + Ascending Volatility
    public static void quickSort(Asset[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(Asset[] arr, int low, int high) {
        // Pivot selection: Median-of-three or simple last element
        Asset pivot = arr[high]; 
        int i = (low - 1);

        for (int j = low; j < high; j++) {
            // Condition: Higher return rate OR (Equal return rate AND lower volatility)
            if (arr[j].returnRate > pivot.returnRate || 
               (arr[j].returnRate == pivot.returnRate && arr[j].volatility < pivot.volatility)) {
                i++;
                Asset temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        Asset temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    public static void main(String[] args) {
        Asset[] portfolio = {
            new Asset("AAPL", 12.0, 5.0),
            new Asset("TSLA", 8.0, 10.0),
            new Asset("GOOG", 15.0, 4.0),
            new Asset("MSFT", 12.0, 3.0) // Same return as AAPL, lower volatility
        };

        System.out.println("Original Portfolio:");
        System.out.println(Arrays.toString(portfolio));

        // Task 1: Merge Sort (Ascending)
        Asset[] mergeData = portfolio.clone();
        mergeSort(mergeData, 0, mergeData.length - 1);
        System.out.println("\nMerge Sorted (Return Rate Asc):");
        System.out.println(Arrays.toString(mergeData));

        // Task 2: Quick Sort (Return DESC, Volatility ASC)
        Asset[] quickData = portfolio.clone();
        quickSort(quickData, 0, quickData.length - 1);
        System.out.println("\nQuick Sorted (Return DESC, Vol ASC):");
        System.out.println(Arrays.toString(quickData));
    }
}