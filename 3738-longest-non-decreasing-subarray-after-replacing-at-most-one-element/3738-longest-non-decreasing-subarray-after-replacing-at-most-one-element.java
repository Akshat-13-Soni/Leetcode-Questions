class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int i = 0;
        int windowLen = 1;
        int drop = 0;       // latest index where element became smaller
        int oldDrop = 0;    // the drop before that one

        for (int j = 1; j < n; j++) {
            if (nums[j] < nums[j-1]) {      // if less, remember this index
                oldDrop = drop;
                drop = j;
            }
            i = Math.max(i, oldDrop);       // only one change allowed

            if (drop > i && drop != j && drop != i+1) {
                // check if changing nums[drop] or nums[drop-1] works
                if (nums[drop+1] < nums[drop-1] && nums[drop-2] > nums[drop]) {
                    i = drop - 1;           // neither works, shrink window
                }
            }
            windowLen = Math.max(windowLen, j-i+1);   // keep the longest
        }
        return windowLen;
    }
}