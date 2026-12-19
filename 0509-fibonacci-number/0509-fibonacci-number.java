class Solution {
    public int fib(int n) {
        int sum = 0;
        int firstNumber = 0;
        int secondNumber = 1;

        if (n <= 1) {
            return n;
        }

        for (int i = 2; i <= n; i++) {
            sum = firstNumber + secondNumber;
            firstNumber = secondNumber;
            secondNumber = sum;
        }

        return sum;

    }
}