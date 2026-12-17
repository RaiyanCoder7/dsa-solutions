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
        if(root == null) {
            return 0;
        }
        Map<Long, Integer> prefixMap = new HashMap<>();
        prefixMap.put(0L, 1);
        return countPaths(root, 0L, targetSum, prefixMap);
    }

    private int countPaths(TreeNode node, long runningSum, long targetSum, Map<Long, Integer> prefixMap) {
        if(node == null) {
            return 0;
        }
        runningSum+= node.val;
        long neededEarlierSum = runningSum - targetSum;
        int pathsEndingHere = prefixMap.getOrDefault(neededEarlierSum, 0);
        prefixMap.put(runningSum, prefixMap.getOrDefault(runningSum, 0) + 1);
        pathsEndingHere+= countPaths(node.left, runningSum, targetSum, prefixMap);
        pathsEndingHere+= countPaths(node.right, runningSum, targetSum, prefixMap);
        prefixMap.put(runningSum, prefixMap.get(runningSum) - 1);
        return pathsEndingHere;
    }
}