import java.util.Arrays;

public class DeterministicSelect {
    public static int select(int[] arr, int k) {
        return selectHelper(arr, 0, arr.length - 1, k);
    }

    private static int selectHelper(int[] arr, int left, int right, int k) {
        if (left == right) return arr[left];

        int pivot = medianOfMedians(arr, left, right);
        int pivotIndex = partition(arr, left, right, pivot);

        if (k == pivotIndex) return arr[k];
        else if (k < pivotIndex) return selectHelper(arr, left, pivotIndex - 1, k);
        else return selectHelper(arr, pivotIndex + 1, right, k);
    }

    private static int medianOfMedians(int[] arr, int left, int right) {
        int n = right - left + 1;
        if (n <= 5) {
            Arrays.sort(arr, left, right + 1);
            return arr[left + n / 2];
        }
        int groups = (int) Math.ceil(n / 5.0);
        int[] medians = new int[groups];
        for (int i = 0; i < groups; i++) {
            int l = left + i * 5;
            int r = Math.min(l + 4, right);
            Arrays.sort(arr, l, r + 1);
            medians[i] = arr[l + (r - l) / 2];
        }
        return medianOfMedians(medians, 0, groups - 1);
    }

    private static int partition(int[] arr, int left, int right, int pivot) {
        while (left <= right) {
            while (arr[left] < pivot) left++;
            while (arr[right] > pivot) right--;
            if (left <= right) {
                int tmp = arr[left]; arr[left] = arr[right]; arr[right] = tmp;
                left++; right--;
            }
        }
        return left - 1;
    }
}
