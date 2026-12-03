/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public void solve(TreeNode root, List<Integer> set) {
        if(root == null) {
            return;
        }

        set.add(root.val);
        solve(root.left, set);
        solve(root.right, set);
    }
    public int findSecondMinimumValue(TreeNode root) {
        List<Integer> set = new ArrayList<>();
        if(root == null) {
            return -1;
        }

        solve(root, set);
        Collections.sort(set);

        int s = root.val;

        for(int num: set) {
            if(num > s) {
                return num;
            }
        }

        return -1;
    }
}