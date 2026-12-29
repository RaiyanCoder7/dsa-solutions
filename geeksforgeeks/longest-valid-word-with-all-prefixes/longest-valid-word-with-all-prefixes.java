class Solution {
    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd;
    }
    
    public String longestValidWord(String[] words) {
        TrieNode root = new TrieNode();
        for(String word : words) {
            TrieNode curr = root;
            for(int i = 0; i < word.length(); i++) {
                int idx = word.charAt(i) - 'a';
                if(curr.children[idx] == null) {
                    curr.children[idx] = new TrieNode();
                }
                curr = curr.children[idx];
            }
            curr.isEnd = true;
        }
        StringBuilder best = new StringBuilder();
        dfs(root, new StringBuilder(), best);
        return best.toString();
    }
    
    private void dfs(TrieNode node, StringBuilder path, StringBuilder best) {
        if(path.length() > best.length() || (path.length() == best.length() && path.compareTo(best) < 0)) {
            best.setLength(0);
            best.append(path);
        }
        for(int i = 0; i < 26; i++) {
            TrieNode child = node.children[i];
            if(child != null && child.isEnd) {
                path.append((char)('a' + i));
                dfs(child, path, best);
                path.deleteCharAt(path.length() - 1);
            }
        }
    }
}