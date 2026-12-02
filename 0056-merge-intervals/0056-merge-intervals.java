import java.util.*;
class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        List<int[]> result = new ArrayList<>();
        for (int[] interval : intervals) {
            if (result.isEmpty() ||
                interval[0] > result.get(result.size() - 1)[1]) {
                result.add(interval);
            } else {
                int[] lastInterval = result.get(result.size() - 1);
                lastInterval[1] = Math.max(
                    lastInterval[1], interval[1]
                );
            }
        }
        return result.toArray(new int[result.size()][]);
    }
}
