class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // Already fed by a bucket placed at i - 1
                if (i > 0 && hamsters.charAt(i - 1) == 'B') {
                    continue;
                }
                // Prefer placing a bucket to the right (i + 1) to potentially feed i + 2 as well
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    // Mark bucket placement conceptually by skipping ahead
                    buckets++;
                    i += 2; // i + 1 has the bucket; i + 2 cannot be fed by it anyway
                } else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                    // Fallback: place bucket to the left (i - 1)
                    buckets++;
                } else {
                    // Neither left nor right is available
                    return -1;
                }
            }
        }

        return buckets;
    }
}
