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
    private int maxSum = 0;

    private static class Info {
            final boolean isBST;
            final int min;
            final int max;
            final int sum;
            Info(boolean isBST, int min, int max, int sum) {
                this.isBST = isBST;
                this.min = min;
                this.max = max;
                this.sum = sum;
            }
        }
    public int maxSumBST(TreeNode root) {
        maxSum = 0;
        dfs(root);
        return maxSum;
    }

    private Info dfs(TreeNode node) {
        if(node == null) {
            return new Info(true, Integer.MAX_VALUE, Integer.MIN_VALUE, 0);
        }
        Info left = dfs(node.left);
        Info right = dfs(node.right);
        if(left.isBST && right.isBST && left.max < node.val && node.val < right.min) {
            int sum = left.sum + right.sum + node.val;
            maxSum = Math.max(maxSum, sum);
            int min = Math.min(left.min, node.val);
            int max = Math.max(right.max, node.val);
            return new Info(true, min, max, sum);
        }
        return new Info(false, 0, 0, 0);
    }
}