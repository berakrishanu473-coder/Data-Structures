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
    // public void inOrder(TreeNode root, PriorityQueue<Integer> pq) {
    //     if(root == null) {
    //         return;
    //     }

    //     inOrder(root.left, pq);
    //     pq.add(root.val);
    //     inOrder(root.right, pq);
    // }
    // public TreeNode buildBST(int[] arr, int l, int r) {
    //     if(l > r) {
    //         return null;
    //     }

    //     int mid = (l + r) / 2;
    //     TreeNode root = new TreeNode(arr[mid]);

    //     root.left = buildBST(arr, l, mid-1);
    //     root.right = buildBST(arr, mid+1, r);

    //     return root;
    // }
    // public TreeNode insertIntoBST(TreeNode root, int val) {
    //     if(root == null) {
    //         return new TreeNode(val);
    //     }
    //     int rVal = root.val;
    //     PriorityQueue<Integer> pq = new PriorityQueue<>();

    //     inOrder(root, pq);
    //     pq.add(val);

    //     int n = pq.size();
    //     int[] arr = new int[n];
    //     for(int i=0;i<n;i++) {
    //         arr[i] = pq.remove();
    //     }

    //     return buildBST(arr, 0, n-1);
    // }

    public TreeNode insertIntoBST(TreeNode root, int val) {
        if(root == null) {
            return new TreeNode(val);
        }

        TreeNode curr = root;

        while(true) {
            if(curr.val > val) {
                if(curr.left != null) curr = curr.left;
                else {
                    curr.left = new TreeNode(val);
                    break;
                }
            } else {
                if(curr.right != null) curr = curr.right;
                else {
                    curr.right = new TreeNode(val);
                    break;
                }
            }
        }

        return root;
    }
}