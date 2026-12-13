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
    private record NodeSum(TreeNode node, int remainingSum) {}

    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root == null) {
            return false;
        }
        Deque<NodeSum> stack = new ArrayDeque<>();
        stack.push(new NodeSum(root, targetSum - root.val));
        while(!stack.isEmpty()) {
            NodeSum curr = stack.pop();
            TreeNode node = curr.node;
            int remaining = curr.remainingSum;
            if(node.left == null && node.right == null && remaining == 0) {
                return true;
            }
            if(node.right != null) {
                stack.push(new NodeSum(node.right, remaining - node.right.val));
            }
            if(node.left != null) {
                stack.push(new NodeSum(node.left, remaining - node.left.val));
            }
        }
        return false;
    }
}