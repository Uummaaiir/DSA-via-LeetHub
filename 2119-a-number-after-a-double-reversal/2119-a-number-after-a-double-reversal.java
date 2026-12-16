class Solution {
    public boolean isSameAfterReversals(int num) {
        int n = num;
        int reverse = 0;
        int reverse2 = 0;

       
        while (n > 0) {
            int remainder = n % 10;
            reverse = reverse * 10 + remainder;
            n = n / 10;
        }

        while (reverse > 0) {
            int remainder = reverse % 10;
            reverse2 = reverse2 * 10 + remainder;
            reverse = reverse / 10;
        }

        return num == reverse2;
    }
}