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
    public String getDirections(TreeNode root, int startValue, int destValue) {
        StringBuilder pathToStart = new StringBuilder();
        StringBuilder pathToDest = new StringBuilder();
        findPath(root, startValue, pathToStart);
        findPath(root, destValue, pathToDest);
        int i = 0;
        int minLen = Math.min(pathToStart.length(), pathToDest.length());
        while(i < minLen && pathToStart.charAt(i) == pathToDest.charAt(i)) {
            i++;
        }
        StringBuilder directions = new StringBuilder();
        int upSteps = pathToStart.length() - i;
        for(int u = 0; u < upSteps; u++) {
            directions.append('U');
        }
        directions.append(pathToDest.substring(i));
        return directions.toString();
    }

    private boolean findPath(TreeNode node, int target, StringBuilder path) {
        if(node == null) {
            return false;
        }
        if(node.val == target) {
            return true;
        }
        path.append('L');
        if(findPath(node.left, target, path)) {
            return true;
        }
        path.deleteCharAt(path.length() - 1);
        path.append('R');
        if(findPath(node.right, target, path)) {
            return true;
        }
        path.deleteCharAt(path.length() - 1);
        return false;
    }
}