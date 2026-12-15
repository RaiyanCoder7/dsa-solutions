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
    public int pathSum(TreeNode root, int targetSum) {
        if (root == null) {
            return 0;
        }
        Map<Long, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0L, 1);
        return dfs(root, 0L, targetSum, prefixCount);
    }

    private int dfs(TreeNode node, long currSum, long targetSum, Map<Long, Integer> prefixCount) {
        if (node == null) {
            return 0;
        }

        currSum += node.val;
        int pathsHere = prefixCount.getOrDefault(currSum - targetSum, 0);

        prefixCount.put(currSum, prefixCount.getOrDefault(currSum, 0) + 1);

        pathsHere += dfs(node.left, currSum, targetSum, prefixCount);
        pathsHere += dfs(node.right, currSum, targetSum, prefixCount);

        // Backtrack so this node's prefix sum is only visible to its own subtree
        prefixCount.put(currSum, prefixCount.get(currSum) - 1);

        return pathsHere;
    }
}