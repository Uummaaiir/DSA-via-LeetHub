class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {

      int num =x;
      int sum=0;

      while(num>0){
        int lastNumber = num%10;
        sum = sum+lastNumber;
        num = num/10;
      }

      if(x%sum==0){
        return sum;
      }else{
        return -1;
      }
        
    }
}