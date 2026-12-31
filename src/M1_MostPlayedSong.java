import java.util.HashMap;
import java.util.Map;

public class M1_MostPlayedSong {
    public static class Result {
        public final int mostFrequent;
        public final int count;
        public final int distinct;

        public Result(int mostFrequent, int count, int distinct) {
            this.mostFrequent = mostFrequent;
            this.count = count;
            this.distinct = distinct;
        }
    }

    // Count-array approach: O(n) time, O(maxId) space (assumes non-negative IDs)
    public static Result solveWithArray(int[] history) {
        if (history == null || history.length == 0) {
            return new Result(-1, 0, 0);
        }

        int maxId = 0;
        for (int id : history) {
            if (id < 0) {
                throw new IllegalArgumentException("Song IDs must be non-negative for array mode");
            }
            if (id > maxId) {
                maxId = id;
            }
        }

        int[] freq = new int[maxId + 1];
        int distinct = 0;
        int bestId = history[0];
        int bestCount = 0;

        for (int id : history) {
            if (freq[id] == 0) {
                distinct++;
            }
            freq[id]++;
            if (freq[id] > bestCount) {
                bestCount = freq[id];
                bestId = id;
            }
        }

        return new Result(bestId, bestCount, distinct);
    }

    // HashMap approach: O(n) time, O(d) space (handles sparse, large, or negative IDs)
    public static Result solveWithMap(int[] history) {
        if (history == null || history.length == 0) {
            return new Result(-1, 0, 0);
        }

        Map<Integer, Integer> freq = new HashMap<>();
        int bestId = history[0];
        int bestCount = 0;

        for (int id : history) {
            int count = freq.getOrDefault(id, 0) + 1;
            freq.put(id, count);
            if (count > bestCount) {
                bestCount = count;
                bestId = id;
            }
        }

        return new Result(bestId, bestCount, freq.size());
    }
}