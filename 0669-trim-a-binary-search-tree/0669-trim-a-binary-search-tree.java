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
    // int preIdx = 0;
    // public void inOrder(TreeNode root, List<Integer> in, int low, int high) {
    //     if(root == null) {
    //         return;
    //     }

    //     inOrder(root.left, in, low, high);
    //     if(root.val >= low && root.val <= high) {
    //         in.add(root.val);
    //     }
    //     inOrder(root.right, in, low, high);
    // }
    // public void preOrder(TreeNode root, List<Integer> pre, int low, int high) {
    //     if(root == null) {
    //         return;
    //     }

    //     if(root.val >= low && root.val <= high) {
    //         pre.add(root.val);
    //     }
    //     preOrder(root.left, pre, low, high);
    //     preOrder(root.right, pre, low, high);
    // }
    // public int findInIdx(List<Integer> in, int p, int l, int h) {
    //     for(int i=l;i<=h;i++) {
    //         if(in.get(i) == p) {
    //             return i;
    //         }
    //     }
    //     return -1;
    // }
    // public TreeNode solve(List<Integer> in, List<Integer> pre, int l, int h) {
    //     if(l > h) {
    //         return null;
    //     }

    //     int ind = findInIdx(in, pre.get(preIdx), l, h);
    //     preIdx++;

    //     TreeNode root = new TreeNode(in.get(ind));
    //     root.left = solve(in, pre, l, ind-1);
    //     root.right = solve(in, pre, ind+1, h);

    //     return root;
    // }
    // public TreeNode trimBST(TreeNode root, int low, int high) {
    //     List<Integer> in = new ArrayList<>();
    //     List<Integer> pre = new ArrayList<>();

    //     inOrder(root, in, low, high);
    //     preOrder(root, pre, low, high);

    //     int n = in.size();

    //     return solve(in, pre, 0, n-1);
    // }

    public TreeNode trimBST(TreeNode root, int low, int high) {
        if(root == null) {
            return null;
        }
        if(root.val < low) {
            return trimBST(root.right, low, high);
        }
        if(root.val > high) {
            return trimBST(root.left, low, high);
        }

        root.left = trimBST(root.left, low, high);
        root.right = trimBST(root.right, low, high);

        return root;
    }
}