class Triple {
    int first;
    int second;
    int third;

    Triple(int first, int second, int third) {
        this.first = first;
        this.second = second;
        this.third = third;
    }
}

class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;

        boolean[][] vis = new boolean[m][n];
        int[][] dis = new int[m][n];
        Queue<Triple> q = new LinkedList<>();

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(mat[i][j] == 0) {
                    vis[i][j] = true;
                    q.add(new Triple(i, j, 0));
                }
            }
        }

        while(!q.isEmpty()) {
            Triple node = q.remove();

            int row = node.first;
            int col = node.second;
            int step = node.third;

            dis[row][col] = step;

            // down
            if(row+1 < m && !vis[row+1][col]) {
                vis[row+1][col] = true;
                q.add(new Triple(row+1, col, step+1));
            }

            // up
            if(row-1 >= 0 && !vis[row-1][col]) {
                vis[row-1][col] = true;
                q.add(new Triple(row-1, col, step+1));
            }

            // left
            if(col-1 >= 0 && !vis[row][col-1]) {
                vis[row][col-1] = true;
                q.add(new Triple(row, col-1, step+1));
            }

            // right
            if(col+1 < n && !vis[row][col+1]) {
                vis[row][col+1] = true;
                q.add(new Triple(row, col+1, step+1));
            }
        }

        return dis;
    }
}