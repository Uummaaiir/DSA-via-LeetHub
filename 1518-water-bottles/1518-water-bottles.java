class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        
        int total = numBottles;
        int empty = numBottles;

        while(empty>=numExchange){

            int newBottles = empty / numExchange; // 15 / 4 = 3
            int remaining = empty % numExchange; // 15 % 4 = 3

            empty = newBottles + remaining;

            total = total + newBottles;
        }

        return total;

    }
}