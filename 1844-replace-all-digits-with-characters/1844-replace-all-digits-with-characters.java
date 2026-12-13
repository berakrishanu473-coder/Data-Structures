class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder str = new StringBuilder(s);

        for(int i=1;i<n;i+=2) {
            char ch = s.charAt(i-1);
            int num = s.charAt(i) - '0';
            str.setCharAt(i, (char) (ch + num));
        }

        return str.toString();
    }
}