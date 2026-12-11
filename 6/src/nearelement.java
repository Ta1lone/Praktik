public class nearelement {

    public static int search(int[] arr, int x) {
        if (x <= arr[0]) {
            return arr[0];
        }
        if (x >= arr[arr.length - 1]) {
            return arr[arr.length - 1];
        }

        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == x) {
                return arr[mid];
            } else if (arr[mid] < x) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (x - arr[high] <= arr[low] - x) {
            return arr[high];
        }
        return arr[low];
    }
}
