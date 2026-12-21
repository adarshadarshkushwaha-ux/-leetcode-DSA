class Solution {
    public int maxProduct(int n) {
        int first = 0, second = 0;
        for (; n > 0; n /= 10) {
            int d = n % 10;
            second = Math.max(second, Math.min(first, d));
            first = Math.max(first, d);
        }
        return first * second;
    }
}