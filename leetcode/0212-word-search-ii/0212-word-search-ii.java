class Solution {

    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word = null;
    }

    TrieNode root = new TrieNode();

    public List<String> findWords(char[][] board, String[] words) {

        List<String> result = new ArrayList<>();

        // Step 1: Build Trie
        for (String word : words) {
            insert(word);
        }

        // Step 2: Start DFS from every cell
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                dfs(board, i, j, root, result);
            }
        }

        return result;
    }

    // Insert word into Trie
    private void insert(String word) {

        TrieNode node = root;

        for (char ch : word.toCharArray()) {

            int index = ch - 'a';

            if (node.children[index] == null) {
                node.children[index] = new TrieNode();
            }

            node = node.children[index];
        }

        node.word = word;
    }

    // DFS + Backtracking
    private void dfs(char[][] board, int i, int j,
                     TrieNode node, List<String> result) {

        char ch = board[i][j];

        if (ch == '#') return;

        int index = ch - 'a';

        if (node.children[index] == null) return;

        node = node.children[index];

        // Word found
        if (node.word != null) {
            result.add(node.word);
            node.word = null;
        }

        // Mark visited
        board[i][j] = '#';

        // Explore four directions
        if (i > 0)
            dfs(board, i - 1, j, node, result);

        if (j > 0)
            dfs(board, i, j - 1, node, result);

        if (i < board.length - 1)
            dfs(board, i + 1, j, node, result);

        if (j < board[0].length - 1)
            dfs(board, i, j + 1, node, result);

        // Backtrack
        board[i][j] = ch;
    }
}