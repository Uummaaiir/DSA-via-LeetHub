class Solution {
    public boolean isPowerOfThree(int n) {

        // Another way recommended - solve by own

        if(n<=0){
            return false;
        }

        while(n > 1){
            if(n % 3!=0){
                return false;
            }
            n = n /3 ;
        }

        return true;


       
        
    }
}