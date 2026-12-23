class Solution {
    public boolean escapeGhosts(int[][] g, int[] target) {
        int h = Integer.MAX_VALUE;
        int tx = target[0], ty = target[1];

        int px = Math.abs(tx - 0);
        int py = Math.abs(ty - 0);

        for(int i=0;i<g.length;i++) {
            h = Math.min(h, (Math.abs(tx - g[i][0]) + Math.abs(ty - g[i][1])));
            // v = Math.min(v, Math.abs(ty - g[i][1]));
        }

        if(px + py >= h) {
            return false;
        }

        return true;
    }
}