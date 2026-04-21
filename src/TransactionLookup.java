import java.util.Arrays;

public class TransactionLookup {
    public static int linearSearch(String[] arr, String target) {
        int comps = 0;
        for (int i = 0; i < arr.length; i++) {
            comps++;
            if (arr[i].equals(target)) {
                System.out.println("Linear Comps: " + comps);
                return i;
            }
        }
        return -1;
    }

    public static void binarySearchCount(String[] arr, String target) {
        Arrays.sort(arr); // Required for Binary Search
        int low = 0, high = arr.length - 1, first = -1;
        
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid].equals(target)) {
                first = mid;
                high = mid - 1; // Look left for first occurrence
            } else if (arr[mid].compareTo(target) < 0) low = mid + 1;
            else high = mid - 1;
        }

        if (first != -1) {
            int count = 0;
            for (int i = first; i < arr.length && arr[i].equals(target); i++) count++;
            System.out.println("Found " + target + " at index " + first + ". Count: " + count);
        }
    }

    public static void main(String[] args) {
        String[] logs = {"accB", "accA", "accB", "accC"};
        linearSearch(logs, "accB");
        binarySearchCount(logs, "accB");
    }
}