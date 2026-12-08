class Solution {
    public int addDigits(int num) {

        while (num >= 10) {
            int sum = 0;

            while (num > 0) {
                int store = num % 10;
                sum = sum + store;
                num = num / 10;
            }

            num = sum;
        }

        return num;
    }
}