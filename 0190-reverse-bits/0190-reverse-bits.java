class Solution {
    public int reverseBits(int n) {
        int res = 0;
        for (int i = 0; i < 32; i++) {
            res = (res << 1) | (n & 1);  // push n's lowest bit onto res
            n >>>= 1;                    // move to the next bit
        }
        return res;
    }
}