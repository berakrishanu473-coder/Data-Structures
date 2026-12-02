import java.util.*;
class Solution {
    public int findLongestChain(int[][] pairs) {
        Arrays.sort(
            pairs,
            Comparator
            .comparingInt((int[] a) -> a[1])
        );

        int n = pairs.length;
        int end = Integer.MIN_VALUE;
        int len = 0;
        
        for(int i=0;i<n;i++) {
            if(end < pairs[i][0]) {
                len++;
                end = pairs[i][1];
            }
        }

        return len;
    }
}