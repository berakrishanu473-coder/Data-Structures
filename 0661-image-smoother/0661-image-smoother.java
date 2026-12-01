class Solution {
    public int average(int[][] img, int i, int j, int m, int n) {
        int sum = img[i][j], c = 1;

        if(i > 0 && img[i-1][j] >= 0) {
            c++;
            sum += img[i-1][j];
        }
        if(i < m-1 && img[i+1][j] >= 0) {
            c++;
            sum += img[i+1][j];
        }
        if(j > 0 && img[i][j-1] >= 0) {
            c++;
            sum += img[i][j-1];
        }
        if(j < n-1 && img[i][j+1] >= 0) {
            c++;
            sum += img[i][j+1];
        }

        if(i > 0 && j > 0 && img[i-1][j-1] >= 0) {
            c++;
            sum += img[i-1][j-1];
        }
        if(i > 0 && j < n-1 && img[i-1][j+1] >= 0) {
            c++;
            sum += img[i-1][j+1];
        }

        if(i < m-1 && j > 0 && img[i+1][j-1] >= 0) {
            c++;
            sum += img[i+1][j-1];
        }
        if(i < m-1 && j < n-1 && img[i+1][j+1] >= 0) {
            c++;
            sum += img[i+1][j+1];
        }

        return sum / c;

    }
    public int[][] imageSmoother(int[][] img) {
        int m = img.length;
        int n = img[0].length;
        int[][] ans = new int[m][n];

        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                ans[i][j] = average(img, i, j, m, n);
            }
        }

        return ans;
    }
}