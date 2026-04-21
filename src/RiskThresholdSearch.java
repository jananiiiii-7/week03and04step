import java.util.Arrays;

public class RiskThresholdSearch {
    public static void findFloorCeiling(int[] bands, int threshold) {
        int low = 0, high = bands.length - 1;
        int floor = -1, ceiling = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (bands[mid] == threshold) {
                System.out.println("Exact match: " + threshold);
                return;
            } else if (bands[mid] < threshold) {
                floor = bands[mid];
                low = mid + 1;
            } else {
                ceiling = bands[mid];
                high = mid - 1;
            }
        }
        System.out.println("Threshold " + threshold + " -> Floor: " + floor + ", Ceiling: " + ceiling);
    }

    public static void main(String[] args) {
        int[] riskBands = {10, 25, 50, 100};
        findFloorCeiling(riskBands, 30);
    }
}