class Solution {
    public boolean wordExist(char[][] board, int i, int j, int k, String word, boolean[][] vis) {
        if(i < 0 || j < 0 || i >= board.length || j >= board[0].length || word.charAt(k) != board[i][j] || vis[i][j]) {
            return false;
        }

        if(k == word.length()-1) return true;

        vis[i][j] = true;

        boolean up = wordExist(board, i-1, j, k+1, word, vis) || 
        wordExist(board, i, j-1, k+1, word, vis) || 
        wordExist(board, i, j+1, k+1, word, vis) || 
        wordExist(board, i+1, j, k+1, word, vis);

        vis[i][j] = false;

        return up;
    }

    public boolean exist(char[][] board, String word) {
        boolean[][] vis = new boolean[board.length][board[0].length];

        for(int i = 0; i < board.length; i++) {
            for(int j = 0; j < board[i].length; j++) {
                if(wordExist(board, i, j, 0, word, vis)) {
                    return true;
                }
            }
        }

        return false;
    }
}