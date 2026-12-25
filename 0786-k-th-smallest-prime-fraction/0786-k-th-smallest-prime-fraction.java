class Solution {
    public class Pair implements Comparable<Pair> {
        int val1;
        int val2;
        double val3;

        public Pair(int v1, int v2, double v3) {
            this.val1 = v1;
            this.val2 = v2;
            this.val3 = v3;
        }

        @Override
        public int compareTo(Pair p2) {
            return Double.compare(this.val3, p2.val3);
        }
    }
    public int[] kthSmallestPrimeFraction(int[] arr, int k) {
        int n = arr.length;
        PriorityQueue<Pair> pq = new PriorityQueue<>();

        for(int i=0;i<n;i++) {
            for(int j=i+1;j<n;j++) {
                double val = (double) arr[i] / arr[j];
                pq.add(new Pair(arr[i], arr[j], val));
            }
        }

        int m = 0;
        while(m < k-1) {
            pq.remove();
            m++;
        }

        Pair curr = pq.remove();
        int i = curr.val1;
        int j = curr.val2;

        return new int[]{i, j};
    }
}