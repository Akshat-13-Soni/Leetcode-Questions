class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        int ans = 0;
        long minDiff = Long.MAX_VALUE;

        long total = 0;
        for (int x : nums) total += x;

        long sumInit = 0;   // now declared OUTSIDE the loop, keeps accumulating

        for (int i = 0; i < n; i++) {
            sumInit += nums[i];                 // add just one new element
            long sumLast = total - sumInit;     // right side = total - left side

            long avgInit = sumInit / (i + 1);
            long avgLast = 0;
            if (n - i - 1 > 0) {
                avgLast = sumLast / (n - i - 1);
            }

            long diffAvg = Math.abs(avgInit - avgLast);

            if (diffAvg < minDiff) {
                minDiff = diffAvg;
                ans = i;
            }
        }
        return ans;
    }
}