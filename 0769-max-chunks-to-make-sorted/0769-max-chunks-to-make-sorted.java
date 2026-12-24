class Solution {
    public int maxChunksToSorted(int[] arr) {
        int n = arr.length, c = 0;

        int[] pre = new int[n];
        pre[0] = arr[0];

        for(int i=1;i<n;i++) {
            pre[i] = arr[i] + pre[i-1];
        }

        for(int i=0;i<n;i++) {
            int sum = (i * (i + 1)) / 2;

            if(pre[i] == sum) {
                c++;
            }
        }

        return c;
    }
}