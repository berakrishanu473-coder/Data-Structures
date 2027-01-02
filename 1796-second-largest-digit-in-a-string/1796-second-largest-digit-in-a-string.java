class Solution {
    public int secondHighest(String s) {
        List<Integer> list = new ArrayList<>();
        int high = -1, sHigh = -1;

        for(int i=0;i<s.length();i++) {
            char ch = s.charAt(i);
            if(ch >= '0' && ch <= '9') {
                int val = ch - '0';
                if(val > high) {
                    sHigh = high;
                    high = val;
                } else if(val == high) {
                    continue;
                } else if(val > sHigh) {
                    sHigh = val;
                }
            }
        }

        return sHigh;
    }
}