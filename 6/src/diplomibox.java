public class diplomibox {

    public static long calculateSize(long n, long w, long h) {
        long minSide = 1;
        long maxSide = Math.max(w, h) * n;
        long result = maxSide;

        while (minSide <= maxSide) {
            long mid = minSide + (maxSide - minSide) / 2;
            long perRow = mid / w;
            long perCol = mid / h;

            boolean fits = false;
            if (perRow > 0 && perCol > 0) {
                if (perRow >= n || perCol >= n || perRow * perCol >= n) {
                    fits = true;
                }
            }

            if (fits) {
                result = mid;
                maxSide = mid - 1;
            } else {
                minSide = mid + 1;
            }
        }

        return result;
    }
}
