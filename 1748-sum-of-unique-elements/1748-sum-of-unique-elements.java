class Solution {
    public int sumOfUnique(int[] nums) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        int sum = 0;
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);   // count occurrences
        }
        for (int num : freq.keySet()) {
            if (freq.get(num) == 1) {                        // appears exactly once
                sum += num;
            }
        }
        return sum;
    }
}