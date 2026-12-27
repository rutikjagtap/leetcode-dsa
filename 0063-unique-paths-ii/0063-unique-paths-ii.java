class Solution {
    int[][] dp;
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int n = obstacleGrid.length;
        int m = obstacleGrid[0].length;
        dp = new int[n][m];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return path(obstacleGrid,n,m,0,0);
    }
    public int path(int[][] obstacleGrid, int n,int m,int i,int j){
        if(i>=n || j>=m){
            return 0;
        }
        if(obstacleGrid[i][j] == 1){
            return 0;
        }
        if(i== n-1 && j== m-1){
            return 1;
        }
        if(dp[i][j] != -1){
            return dp[i][j];
        }
        int right = path(obstacleGrid,n,m,i+1,j);
        int down = path(obstacleGrid,n,m,i,j+1);
        dp[i][j] = right + down;
        return dp[i][j];
    }
}