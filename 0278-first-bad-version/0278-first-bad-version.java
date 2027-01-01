/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int lb = 1, ub = n;

        while (lb <= ub) {
            int mid = lb + (ub - lb) / 2;

            if (isBadVersion(mid) == true) {
                if (isBadVersion(mid - 1)) {
                    return firstBadVersion(mid - 1);
                } else {
                    return mid;
                }
            } else {
                lb = mid + 1;
            }
        }
        return -1;
    }
}