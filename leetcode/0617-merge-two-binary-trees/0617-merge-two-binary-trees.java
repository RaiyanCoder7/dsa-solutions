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
    private record Pair(TreeNode merged, TreeNode t1, TreeNode t2) {}

    public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
        if(root1 == null) {
            return root2;
        }
        if(root2 == null) {
            return root1;
        }
        TreeNode mergedRoot = new TreeNode(root1.val + root2.val);
        Deque<Pair> q = new ArrayDeque<>();
        q.offer(new Pair(mergedRoot, root1, root2));
        while(!q.isEmpty()) {
            Pair curr = q.poll();
            TreeNode m = curr.merged;
            TreeNode a = curr.t1;
            TreeNode b = curr.t2;
            if(a.left != null && b.left != null) {
                m.left = new TreeNode(a.left.val + b.left.val);
                q.offer(new Pair(m.left, a.left, b.left));
            } else {
                m.left = (a.left != null) ? a.left : b.left;
            }
            if(a.right != null && b.right != null) {
                m.right = new TreeNode(a.right.val + b.right.val);
                q.offer(new Pair(m.right, a.right, b.right));
            } else {
                m.right = (a.right != null) ? a.right : b.right;
            }
        }
        return mergedRoot;
    }
}