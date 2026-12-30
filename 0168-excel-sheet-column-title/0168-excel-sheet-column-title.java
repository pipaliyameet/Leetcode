class Solution {
    public String convertToTitle(int columnNumber) {

        int temp = columnNumber;
        String s = "";

        while(temp != 0){
            s = String.valueOf((char)('A' + (temp - 1) % 26)) + s;
            temp = (temp - 1) / 26;
        }

        return s;
    }
}