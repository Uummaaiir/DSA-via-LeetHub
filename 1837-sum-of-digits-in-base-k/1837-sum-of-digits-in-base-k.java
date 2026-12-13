class Solution {
    public int sumBase(int n, int k) {
        int num = n;
        int sum = 0;
        int store = 0;

        while(num>0 & k>0){
            store = num%k;
            sum = sum + store;
            num= num/k;
        }

        return sum;
    }
}