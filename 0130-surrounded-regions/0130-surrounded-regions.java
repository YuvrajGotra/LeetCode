class Pair {
    int first;
    int second;

    Pair(int first, int second) {
        this.first = first;
        this.second = second;
    }
}

class Solution {
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;

        boolean[][] vis = new boolean[m][n];
        Queue<Pair> q = new LinkedList<>();

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(i == 0 || j == 0 || i == m-1 || j == n-1) {
                    if(board[i][j] == 'O') {
                        q.add(new Pair(i, j));
                        vis[i][j] = true;
                        
                        while(!q.isEmpty()) {
                            Pair node = q.poll();
                            
                            int row = node.first;
                            int col = node.second;
                            
                            // up
                            if(row-1 >= 0 && !vis[row-1][col] && board[row-1][col] == 'O') {
                                vis[row-1][col] = true;
                                q.add(new Pair(row-1, col));
                            }
                            
                            // down
                            if(row+1 < m && !vis[row+1][col] && board[row+1][col] == 'O') {
                                vis[row+1][col] = true;
                                q.add(new Pair(row+1, col));
                            }
                            
                            // left
                            if(col-1 >= 0 && !vis[row][col-1] && board[row][col-1] == 'O') {
                                vis[row][col-1] = true;
                                q.add(new Pair(row, col-1));
                            }
                            
                            // right
                            if(col+1 < n && !vis[row][col+1] && board[row][col+1] == 'O') {
                                vis[row][col+1] = true;
                                q.add(new Pair(row, col+1));
                            }
                        }
                        
                    }
                }
            }
        }

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(vis[i][j]) {
                    board[i][j] = 'O';
                }
                else {
                    board[i][j] = 'X';
                }
            }
        }
    }
}