class Solution {
    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
    }
    
    public static int countSubs(String s) {
        TrieNode root = new TrieNode();
        int count = 0;
        for(int i = 0; i < s.length(); i++) {
            TrieNode curr = root;
            for(int j = i; j < s.length(); j++) {
                int idx = s.charAt(j) - 'a';
                if(curr.children[idx] == null) {
                    curr.children[idx] = new TrieNode();
                    count++;
                }
                curr = curr.children[idx];
            }
        }
        return count;
    }
}