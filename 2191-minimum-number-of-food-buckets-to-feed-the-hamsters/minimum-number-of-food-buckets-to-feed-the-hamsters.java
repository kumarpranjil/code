class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // Prefer placing a bucket to the right so it can also feed i + 2
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    i += 2; // Skip the bucket at i + 1 and the already-fed hamster at i + 2
                } else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                } else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}