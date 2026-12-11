public class rootfind {

    private static double f(double x) {
        return x * x - x + Math.sqrt(x);
    }

    public static double findRoot(double a) {
        double low = 1.0;
        double high = a;

        for (int i = 0; i < 100; i++) {
            double mid = low + (high - low) / 2.0;

            if (f(mid) > a) {
                high = mid;
            } else {
                low = mid;
            }
        }

        return high;
    }
}