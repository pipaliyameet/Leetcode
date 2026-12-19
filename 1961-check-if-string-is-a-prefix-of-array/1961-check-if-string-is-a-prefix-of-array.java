class Solution {
    public boolean isPrefixString(String s, String[] words) {
        
        int i = 0;

        for(int j = 0; j < words.length; j++){

            int len = words[j].length();
            if(i + len > s.length()) return false;

            if(!words[j].equals(s.substring(i, i + len))) return false;

            i += len;
            if(i == s.length()) return true;
        }

        return false;
    }
}