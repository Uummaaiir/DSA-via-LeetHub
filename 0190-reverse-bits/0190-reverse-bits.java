class Solution {
    public int reverseBits(int n) {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            int lastBit = n & 1;
            result = result << 1;      // Make space
            result = result | lastBit; // Insert bit
            n = n >>> 1;               // Unsigned right shift
        }
        return result;
    }
}
