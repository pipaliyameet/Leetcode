class Solution {
    public String replaceDigits(String s) {
        
        StringBuilder ans = new StringBuilder();

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) ans.append((char) (s.charAt(i - 1) + (ch - '0')));

            else ans.append(ch);
        }

        return ans.toString();
    }
}