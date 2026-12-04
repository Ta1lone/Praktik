public class mintree {
    private int[] data;
    private int size;

    public mintree(int[] arr) {
        this.size = arr.length;
        this.data = new int[4 * size];
        init(arr, 0, 0, size - 1);
    }

    private void init(int[] arr, int node, int left, int right) {
        if (left == right) {
            data[node] = arr[left];
        } else {
            int mid = left + (right - left) / 2;
            int leftChild = 2 * node + 1;
            int rightChild = 2 * node + 2;

            init(arr, leftChild, left, mid);
            init(arr, rightChild, mid + 1, right);

            data[node] = Math.min(data[leftChild], data[rightChild]);
        }
    }

    public int rangeMin(int from, int to) {
        return searchMin(0, 0, size - 1, from, to - 1);
    }

    private int searchMin(int node, int left, int right, int qLeft, int qRight) {
        if (qRight < left || qLeft > right) {
            return Integer.MAX_VALUE;
        }
        if (qLeft <= left && right <= qRight) {
            return data[node];
        }

        int mid = left + (right - left) / 2;
        int resLeft = searchMin(2 * node + 1, left, mid, qLeft, qRight);
        int resRight = searchMin(2 * node + 2, mid + 1, right, qLeft, qRight);

        return resLeft < resRight ? resLeft : resRight;
    }
}