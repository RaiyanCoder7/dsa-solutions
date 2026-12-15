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
    private record State(TreeNode node, int minVal, int maxVal) {}

    public int maxAncestorDiff(TreeNode root) {
        if(root == null) {
            return 0;
        }
        Deque<State> stack = new ArrayDeque<>();
        stack.push(new State(root, root.val, root.val));
        int best = 0;
        while(!stack.isEmpty()) {
            State curr = stack.pop();
            TreeNode node = curr.node;
            int minVal = curr.minVal;
            int maxVal = curr.maxVal;
            best = Math.max(best, Math.max(Math.abs(node.val - minVal), Math.abs(node.val - maxVal)));
            int nextMin = Math.min(minVal, node.val);
            int nextMax = Math.max(maxVal, node.val);
            if(node.right != null) {
                stack.push(new State(node.right, nextMin, nextMax));
            }
            if(node.left != null) {
                stack.push(new State(node.left, nextMin, nextMax));
            }
        }
        return best;
    }
}