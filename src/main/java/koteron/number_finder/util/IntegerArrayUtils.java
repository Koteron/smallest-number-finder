package koteron.number_finder.util;

public class IntegerArrayUtils {

    public static int quickSelectNthMin(int[] arr, int n) {
        return quickSelectNthMin(arr, 0, arr.length - 1, n);
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high], pivotloc = low;
        for (int i = low; i <= high; i++) {
            if (arr[i] < pivot) {
                int temp = arr[i];
                arr[i] = arr[pivotloc];
                arr[pivotloc] = temp;
                pivotloc++;
            }
        }

        int temp = arr[high];
        arr[high] = arr[pivotloc];
        arr[pivotloc] = temp;

        return pivotloc;
    }

    private static int quickSelectNthMin(int[] arr, int low, int high, int k) {
        int partition = partition(arr, low, high);

        if (partition == k - 1)
            return arr[partition];
        else if (partition < k - 1)
            return quickSelectNthMin(arr, partition + 1, high, k);
        else
            return quickSelectNthMin(arr, low, partition - 1, k);
    }
}
