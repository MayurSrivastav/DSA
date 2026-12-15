class Solution {
    int m, n;
    int r, c;

    void dfs(int[][] land, int i, int j) {
        if(i < 0 || j < 0 || i >= m || j >= n || land[i][j] == 0) {
            return;
        }

        land[i][j] = 0;

        r = Math.max(r, i);
        c = Math.max(c, j);

        dfs(land, i + 1, j);
        dfs(land, i - 1, j);
        dfs(land, i, j + 1);
        dfs(land, i, j - 1);
    }

    public int[][] findFarmland(int[][] land) {
        m = land.length;
        n = land[0].length;

        List<int[]> list = new ArrayList<>();

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {

                if(land[i][j] == 1) {
                    r = i;
                    c = j;

                    dfs(land, i, j);

                    list.add(new int[]{i, j, r, c});
                }
            }
        }

        return list.toArray(new int[list.size()][]);
    }
}