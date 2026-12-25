class Solution {
    public boolean exist(char[][] board, String word) {
        int[] boardCount = new int[128];
        int[] wordCount = new int[128];
        for (char[] row : board) {
            for (char ch : row) {
                boardCount[ch]++;
            }
        }
        for (char ch : word.toCharArray()) {
            wordCount[ch]++;
        }
        for (int i = 0; i < 128; i++) {
            if (wordCount[i] > boardCount[i]) {
                return false;
            }
        }
        if (boardCount[word.charAt(0)] >
            boardCount[word.charAt(word.length() - 1)]) {
            word = new StringBuilder(word).reverse().toString();
        }
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (dfs(board, word, i, j, 0)) {
                    return true;
                }
            }
        }
        return false;
    }
    private boolean dfs(char[][] board, String word,
                        int r, int c, int index) {
        if (r < 0 || c < 0 ||
            r >= board.length || c >= board[0].length) {
            return false;
        }
        if (board[r][c] != word.charAt(index)) {
            return false;
        }
        if (index == word.length() - 1) {
            return true;
        }
        char temp = board[r][c];
        board[r][c] = '#';
        boolean found =
            dfs(board, word, r - 1, c, index + 1) ||
            dfs(board, word, r + 1, c, index + 1) ||
            dfs(board, word, r, c - 1, index + 1) ||
            dfs(board, word, r, c + 1, index + 1);
        board[r][c] = temp;
        return found;
    }
}