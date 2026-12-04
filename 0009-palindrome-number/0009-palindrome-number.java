class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0 || (x % 10 == 0 && x != 0)) return false;

        int rev = 0;
        while (x > rev) {
            rev = rev * 10 + x % 10;  // move last digit of x onto rev
            x /= 10;
        }

        // even digits: x == rev, odd digits: x == rev / 10 (drop the middle digit)
        return x == rev || x == rev / 10;
    }
}