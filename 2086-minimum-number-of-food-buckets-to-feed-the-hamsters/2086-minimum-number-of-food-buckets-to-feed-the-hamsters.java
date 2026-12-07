class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int bucketCount = 0;
        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    bucketCount++;
                    i += 2;                // bucket at i+1 also feeds i+2, so skip it
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    bucketCount++;         // bucket at i-1
                } else {                   //situations like H, .HH, HH., .HHH., etc...
                    return -1;
                }
            }
        }
        return bucketCount;
    }
}