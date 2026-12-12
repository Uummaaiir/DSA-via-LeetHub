class Solution {
    public int alternateDigitSum(int n) {
        int num = n;
        int store = 0;
        int sum = 0;
        int sign = 1;

        while (num > 0) {
            store = num % 10;
            sum = sum + (store * sign);
            sign = -sign;
            num = num / 10;
        }

        return sum * -sign;
    }
}