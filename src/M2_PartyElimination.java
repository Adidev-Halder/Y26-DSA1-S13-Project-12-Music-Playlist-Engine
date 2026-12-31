public class M2_PartyElimination {
    // 1-indexed Josephus survivor for n songs, eliminating every kth song.
    // Recurrence (0-indexed): f(1, k) = 0; f(n, k) = (f(n - 1, k) + k) % n
    public static int josephusRecursive(int n, int k) {
        if (n <= 0 || k <= 0) {
            throw new IllegalArgumentException("n and k must be positive");
        }
        return helper(n, k) + 1;
    }

    private static int helper(int n, int k) {
        if (n == 1) {
            return 0;
        }
        return (helper(n - 1, k) + k) % n;
    }
}
