class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        
        char[] ans = s.toCharArray();
        long sum = 0;

        for(int i = 0; i < shifts.length; i++) sum += shifts[i];
        
        for(int i = 0; i < ans.length; i++){

            int ch = ans[i] - 'a';

            ch = (int) ((ch + sum) % 26);

            ans [i] = (char) (ch + 'a');

            sum -= shifts[i];
        }

        return new String(ans);
    }
}