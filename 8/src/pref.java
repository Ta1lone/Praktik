public class pref {
    public static void buildPrefixSums(int[] a) {
        for (int i = 1; i < a.length; i++) {
            a[i] = a[i] + a[i - 1];
        }
    }

    public static int getSum(int[] a, int i, int j) {
        if (i == 0) {
            return a[j];
        }
        return a[j] - a[i - 1];
    }
}