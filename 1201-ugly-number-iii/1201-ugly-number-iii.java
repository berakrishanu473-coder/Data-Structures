class Solution {
    public long gcd(long a, long b) {
        if(b == 0) return a;

        return gcd(b, a % b);
    }
    public long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        long l = 1, r = (long) (2 * Math.pow(10, 9));

        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        while(l < r) {
            long mid = l + (r - l) / 2;

            long count = (mid / a) + (mid / b) + (mid / c) -
                         (mid / ab) - (mid / bc) - (mid / ac)
                         + (mid / abc);

            if(count < n) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }

        return (int) l;
    }
}