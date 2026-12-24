class Solution {
    // public boolean isToeplitzMatrix(int[][] matrix) {
    //     int m = matrix.length, n = matrix[0].length;
    //     List<List<Integer>> set = new ArrayList<>();

    //     for(int i=0;i<m;i++) {
    //         List<Integer> s = new ArrayList<>();
    //         for(int k=i, j=n-1; k>=0 && j>=0; k--,j--) {
    //             if(s.size() > 0 && !s.contains(matrix[k][j])) {
    //                 return false;
    //             } else {
    //                 s.add(matrix[k][j]);
    //             }
    //         }

    //         set.add(s);
    //     }

    //     for(int j=n-2;j>=0;j--) {
    //         List<Integer> s = new ArrayList<>();
    //         for(int i=m-1, k=j; k>=0 && i>=0; k--,i--) {
    //             if(s.size() > 0 && !s.contains(matrix[i][k])) {
    //                 return false;
    //             } else {
    //                 s.add(matrix[i][k]);
    //             }
    //         }

    //         set.add(s);
    //     }

    //     return true;
    // }

    public boolean isToeplitzMatrix(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;

        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                if(i > 0 && j > 0 && matrix[i][j] != matrix[i-1][j-1]) {
                    return false;
                }
            }
        }

        return true;
    }
}