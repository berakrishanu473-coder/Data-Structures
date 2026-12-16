class Solution {
    public boolean isPalin(String s) {
        int l = 0, r = s.length() - 1;

        while(l <= r) {
            if(s.charAt(l) != s.charAt(r)) {
                return false;
            }
            l++;
            r--;
        }

        return true;
    }
    public boolean validPalindrome(String s) {
        int n = s.length();
        int l = 0, r = n - 1;

        while(l <= r) {
            if(s.charAt(l) != s.charAt(r)) {
                if(isPalin(s.substring(l, r)) || isPalin(s.substring(l+1, r+1))) {
                    return true;
                } else {
                    return false;
                }
            }

            l++;
            r--;
        }

        return true;
    }
}