class Solution {
    private static class TrieNode {
        TrieNode[] children = new TrieNode[2];
    }

    public int findMaximumXOR(int[] nums) {
        TrieNode root = new TrieNode();
        for(int num : nums) {
            TrieNode curr = root;
            for(int bit = 31; bit >= 0; bit--) {
                int b = (num >>> bit) & 1;
                if(curr.children[b] == null) {
                    curr.children[b] = new TrieNode();
                }
                curr = curr.children[b];
            }
        }
        int maxXor = 0;
        for(int num : nums) {
            TrieNode curr = root;
            int currXor = 0;
            for(int bit = 31; bit >= 0; bit--) {
                int b = (num >>> bit) & 1;
                int want = 1 - b;
                if(curr.children[want] != null) {
                    currXor |= (1 << bit);
                    curr = curr.children[want];
                } else {
                    curr = curr.children[b];
                }
            }
            if(currXor > maxXor) {
                maxXor = currXor;
            }
        }
        return maxXor;
    }
}