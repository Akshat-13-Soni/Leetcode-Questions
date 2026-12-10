class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);              // value -> index
        }

        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int idx = map.get(oldVal);        // where oldVal lives
            nums[idx] = newVal;               // replace it in the array

            map.remove(oldVal);               // oldVal no longer exists
            map.put(newVal, idx);             // newVal now lives at idx
        }
        return nums;
    }
}