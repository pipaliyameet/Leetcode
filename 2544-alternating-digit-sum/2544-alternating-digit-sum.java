class Solution {
    public int alternateDigitSum(int n) {
        
        int temp = 0;

        while(n > 0){
            temp = (temp * 10) + (n % 10);
            n /= 10;
        }

        int digit = 1, sum = 0;

        while(temp > 0){
            if(digit++ % 2 == 0) sum -= temp%10;
            else sum += temp%10;
            temp /= 10;
        }

        return sum;
    }
}