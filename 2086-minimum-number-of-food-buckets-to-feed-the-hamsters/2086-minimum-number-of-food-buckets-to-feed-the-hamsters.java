class Solution {
    public int minimumBuckets(String ham) {
        int n = ham.length();
        StringBuilder str = new StringBuilder(ham);
        int ans = 0;
        
        for(int i=0;i<n;i++) {
            char ch = ham.charAt(i);

            if(ch == 'H') {
                if((i-1 >= 0 && str.charAt(i-1) == 'H') && (i+1 < n && str.charAt(i+1) == 'H')) {
                    return -1;
                } else if((i-1 >= 0 && str.charAt(i-1) == 'F')) {
                    continue;
                } else if((i+1 < n && str.charAt(i+1) == '.')) {
                    str.setCharAt(i+1, 'F');
                    ans++;
                } else if((i+1 < n && str.charAt(i+1) == 'H') && (i-1 >= 0 && str.charAt(i-1) == '.')) {
                    str.setCharAt(i-1, 'F');
                    ans++;
                } else if((i+1 < n && str.charAt(i+1) == '.') && (i-1 < 0)) {
                    str.setCharAt(i+1, 'F');
                    ans++;
                } else if((i+1 >= n) && (i-1 >= 0 && str.charAt(i-1) == '.')) {
                    str.setCharAt(i-1, 'F');
                    ans++;
                } else if((i+1 < n && str.charAt(i+1) == 'H') && (i-1 < 0)) {
                    return -1;
                } else if((i-1 >= 0 && str.charAt(i-1) == 'H') && (i+1 >= n)) {
                    return -1;
                } else if((i+1 >= n) && (i-1 < 0)) {
                    return -1;
                }
            }
        }

        return ans;
    }
}