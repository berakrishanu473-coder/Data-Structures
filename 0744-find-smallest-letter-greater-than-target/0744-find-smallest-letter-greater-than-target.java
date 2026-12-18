class Solution {
    public char nextGreatestLetter(char[] l, char tar) {
        int n = l.length;
        int left = 0, right = n - 1;
        char ans = l[0];

        while(left <= right) {
            int mid = left + (right - left) / 2;

            if(l[mid] > tar) {
                ans = l[mid];
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return ans;
    }
}