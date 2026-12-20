class Solution {
    // public long subArrayRanges(int[] nums) {
    //     int n = nums.length;
    //     long sum = 0;
    //     PriorityQueue<Integer> pq1 = new PriorityQueue<>();
    //     PriorityQueue<Integer> pq2 = new PriorityQueue<>(Comparator.reverseOrder());

    //     for(int i=0;i<n;i++) {
    //         for(int j=i;j<n;j++) {
    //             pq1.add(nums[j]);
    //             pq2.add(nums[j]);

    //             sum += pq2.peek() - pq1.peek();
    //         }

    //         pq1.clear();
    //         pq2.clear();
    //     }

    //     return sum;
    // }

    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sum = 0;

        for(int i=0;i<n;i++) {
            int min = nums[i];
            int max = nums[i];

            for(int j=i;j<n;j++) {
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);

                sum += max - min;
            }
        }

        return sum;
    }
}