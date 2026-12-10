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
    private record Item(TreeNode node, long pos) {}

    public int widthOfBinaryTree(TreeNode root) {
        if(root == null) return 0;
        Deque<Item> q = new ArrayDeque<>();
        q.offer(new Item(root, 0L));
        int maxWidth = 0;
        while(!q.isEmpty()) {
            int size = q.size();
            long startPos = q.peekFirst().pos;
            long first = 0;
            long last = 0;
            for(int i = 0; i < size; i++) {
                Item curr = q.poll();
                long normalizedPos = curr.pos - startPos;
                if(i == 0) first = normalizedPos;
                if(i == size - 1) last = normalizedPos;
                if(curr.node.left != null) {
                    q.offer(new Item(curr.node.left, 2 * normalizedPos));
                }
                if(curr.node.right != null) {
                    q.offer(new Item(curr.node.right, 2 * normalizedPos + 1));
                }
            }
            maxWidth = Math.max(maxWidth, (int) (last - first + 1));
        }
        return maxWidth;
    }
}