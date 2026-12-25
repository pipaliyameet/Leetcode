class Solution {

    int mod = 1337;

    private int pow(int a, int k){
        
        int result = 1;

        for(int i = 0; i < k; i++) result = (result * a) % mod;

        return result;
    }

    public int superPow(int a, int[] b) {

        int result = 1;

        for(int i = 0; i < b.length; i++) result = (pow(result, 10) * pow(a % mod, b[i] % mod)) % mod;

        return result;
    }       
}