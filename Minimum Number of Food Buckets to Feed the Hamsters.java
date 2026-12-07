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
