import java.util.*;
class Solution {
    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word = null;
    }
    public List<String> findWords(char[][] board, String[] words) {
        List<String> result = new ArrayList<>();
        TrieNode root = new TrieNode();
        for (String word : words) {
            insert(root, word);
        }
        int m = board.length;
        int n = board[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dfs(board, i, j, root, result);
            }
        }
        return result;
    }
    private void insert(TrieNode root, String word) {
        TrieNode current = root;
        for (char ch : word.toCharArray()) {
            int index = ch - 'a';
            if (current.children[index] == null) {
                current.children[index] = new TrieNode();
            }
            current = current.children[index];
        }
        current.word = word;
    }
    private void dfs(
        char[][] board,
        int row,
        int col,
        TrieNode parent,
        List<String> result
    ) {
        int m = board.length;
        int n = board[0].length;
        if (row < 0 || col < 0 || row >= m || col >= n) {
            return;
        }
        char ch = board[row][col];
        if (ch == '#') {
            return;
        }
        int index = ch - 'a';
        TrieNode node = parent.children[index];
        if (node == null) {
            return;
        }
        if (node.word != null) {
            result.add(node.word);
            node.word = null;
        }
        board[row][col] = '#';
        dfs(board, row - 1, col, node, result); 
        dfs(board, row + 1, col, node, result); 
        dfs(board, row, col - 1, node, result); 
        dfs(board, row, col + 1, node, result); 
        board[row][col] = ch;
        if (isEmpty(node)) {
            parent.children[index] = null;
        }
    }
    private boolean isEmpty(TrieNode node) {
        for (TrieNode child : node.children) {
            if (child != null) {
                return false;
            }
        }
        return true;
    }
}