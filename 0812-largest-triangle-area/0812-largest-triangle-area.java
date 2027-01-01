class Solution {
    public double largestTriangleArea(int[][] p) {
        double ans = 0;
        int n = p.length;

        for (int i = 0; i < n - 2; i++) {
            for (int j = i + 1; j < n - 1; j++) {
                for (int k = j + 1; k < n; k++) {
                    int x1 = p[i][0], x2 = p[j][0], x3 = p[k][0];
                    int y1 = p[i][1], y2 = p[j][1], y3 = p[k][1];
                    double area = (double) (Math.abs((x1 * (y2 - y3)) + (x2 * (y3 - y1)) + (x3 * (y1 - y2))));

                    ans = Math.max(ans, area);
                }
            }
        }

        return ans / 2;
    }
}