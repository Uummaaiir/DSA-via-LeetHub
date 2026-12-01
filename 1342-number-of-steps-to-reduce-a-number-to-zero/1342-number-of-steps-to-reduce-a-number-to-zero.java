class Solution {
    public int numberOfSteps(int num) {
        int steps = 0; // Keep track of the steps
        
        while (num > 0) { // Keep going until num reaches 0
            if (num % 2 == 0) {
                num = num / 2;
            } else {
                num = num - 1;
            }
            steps++; // Increment the step count after each operation
        }
        
        return steps; // Return the final count
    }
}
