class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length(), m = words.length;
        int idx = 0;

        for(int i=0;i<m;i++) {
            if(s.contains(words[i]) && s.charAt(idx) == words[i].charAt(0)) {
                idx += words[i].length(); 
            } else {
                return false;
            }

            if(idx == n) {
                return true;
            } else if(idx > n) {
                return false;
            }
        }

        return false;
    }
}