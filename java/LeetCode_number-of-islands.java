class Solution {
    private int ans = 0;
    private static int[] xMove = {-1, 1, 0, 0};
    private static int[] yMove = {0, 0, -1, 1};

    public int numIslands(char[][] grid) {
        // DFS 로 찾기
        // 근데 따로 체크 안하고 걍 0으로 바꾸면 될것같음 ㅇㅇ

        for(int i=0; i<grid.length; i++) {
            for(int j=0; j<grid[0].length; j++) {
                dfs(grid, i, j, true);
            }
        }

        return ans;
    }

    private void dfs(char[][] grid, int x, int y, boolean fromMain) {
        if(x<0 || y<0 || x>=grid.length || y>=grid[0].length) return;
        if(grid[x][y] != '1') return;
        grid[x][y] = '0';
        if(fromMain) ans++;

        for(int i=0; i<4; i++) {
            dfs(grid, x+xMove[i], y+yMove[i], false);
        }
    }
}
