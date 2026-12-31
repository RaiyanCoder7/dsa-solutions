class Solution {
    private static class TrieNode {
        TrieNode[] children = new TrieNode[2];
    }

    public int[] maximizeXor(int[] nums, int[][] queries) {
        Arrays.sort(nums);

        int qLen = queries.length;
        int[][] indexedQueries = new int[qLen][3];
        for (int i = 0; i < qLen; i++) {
            indexedQueries[i][0] = queries[i][0]; // x
            indexedQueries[i][1] = queries[i][1]; // m
            indexedQueries[i][2] = i;             // original index
        }
        Arrays.sort(indexedQueries, (a, b) -> Integer.compare(a[1], b[1]));

        TrieNode root = new TrieNode();
        int[] ans = new int[qLen];
        int p = 0;

        for (int[] q : indexedQueries) {
            int x = q[0];
            int m = q[1];
            int idx = q[2];

            while (p < nums.length && nums[p] <= m) {
                insert(root, nums[p]);
                p++;
            }

            if (p == 0) {
                ans[idx] = -1;
            } else {
                ans[idx] = queryMaxXor(root, x);
            }
        }

        return ans;
    }

    private void insert(TrieNode root, int num) {
        TrieNode curr = root;
        for (int bit = 31; bit >= 0; bit--) {
            int b = (num >>> bit) & 1;
            if (curr.children[b] == null) {
                curr.children[b] = new TrieNode();
            }
            curr = curr.children[b];
        }
    }

    private int queryMaxXor(TrieNode root, int x) {
        TrieNode curr = root;
        int xor = 0;
        for (int bit = 31; bit >= 0; bit--) {
            int b = (x >>> bit) & 1;
            int want = 1 - b;
            if (curr.children[want] != null) {
                xor |= (1 << bit);
                curr = curr.children[want];
            } else {
                curr = curr.children[b];
            }
        }
        return xor;
    }
}