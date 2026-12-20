class Solution {
    public boolean isPowerOfTwo(int n) {
        int x = 0;

        while (n >= Math.pow(2, x)) {

            double powerTwo = Math.pow(2, x);

            if (powerTwo == n) {
                return true;
            }

            x++;
        }

        return false;
    }
}