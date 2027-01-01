
class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> set = new HashSet<>();
        while (n != 1 && !set.contains(n)) {
            set.add(n);
            int squareSum = 0;
            while (n > 0) {
                int digit = n % 10;
                squareSum += digit * digit;
                n /= 10;
            }
            n = squareSum;
        }
        return n == 1;
    }
}