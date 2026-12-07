class Solution {
    public int minimumBuckets(String ham) {
        int n = ham.length();
        StringBuilder str = new StringBuilder(ham);
        int ans = 0;
        
        for(int i=0;i<n;i++) {
            char ch = ham.charAt(i);

            if(ch == 'H') {
                if(i-1 >= 0 && str.charAt(i-1) == 'F') {
                    continue;
                }

                if(i+1 < n && str.charAt(i+1) == '.') {
                    str.setCharAt(i+1, 'F');
                    ans++;
                } else if(i-1 >= 0 && str.charAt(i-1) == '.') {
                    str.setCharAt(i-1, 'F');
                    ans++;
                } else {
                    return -1;
                }
            }
        }

        return ans;
    }
}