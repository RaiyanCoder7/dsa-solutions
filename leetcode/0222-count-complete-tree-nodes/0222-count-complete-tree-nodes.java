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
    public int countNodes(TreeNode root) {
        if(root == null) {
            return 0;
        }
        int leftEdges = getLeftEdgeDepth(root);
        int rightEdges = getRightEdgeDepth(root);
        if(leftEdges == rightEdges) {
            return (1 << (leftEdges + 1)) - 1;
        }
        return 1 + countNodes(root.left) + countNodes(root.right);
    }

    private int getLeftEdgeDepth(TreeNode node) {
        int edges = 0;
        while(node.left != null) {
            edges++;
            node = node.left;
        }
        return edges;
    }

    private int getRightEdgeDepth(TreeNode node) {
        int edges = 0;
        while(node.right != null) {
            edges++;
            node = node.right;
        }
        return edges;
    }
}