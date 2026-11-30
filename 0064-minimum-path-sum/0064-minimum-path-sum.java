class Solution {
    public int minPathSum(int[][] grid) {
        return tabulation(grid);
        // int m=grid.length;
        // int n=grid[0].length;
        // int[][]memo=new int[m][n];
        // for(int i=0;i<m;i++){
        //     for(int j=0;j<n;j++){
        //         memo[i][j]=-1;
        //     }
        // }
        // return helperMemo(grid,0,0,memo);
    }
    int helper(int[][]grid,int r,int c,int sum,int min){
        if(r<grid.length && c<grid[0].length){
            sum+=grid[r][c];
        }
        if(r==grid.length-1 && c==grid[0].length-1){
            if(sum<min){
                min=sum;
            }
            return min;
        }
        int left=Integer.MAX_VALUE;
        int right=Integer.MAX_VALUE;
        if(r<grid.length-1){
            left= helper(grid,r+1,c,sum,min);
        }
        if(c<grid[0].length-1){
            right= helper(grid,r,c+1,sum,min);
        }
        return Math.min(left,right) ;
    }
    int helperMemo(int[][]grid,int r,int c,int[][]memo){
        if(r>=grid.length || c>=grid[0].length){
            return Integer.MAX_VALUE;
        }
        if(r==grid.length-1 && c==grid[0].length-1){
            return grid[r][c];
        }
        if(memo[r][c]!=-1){
            return memo[r][c];
        }
        int left=helperMemo(grid,r+1,c,memo);
        int right=helperMemo(grid,r,c+1,memo);
        memo[r][c]=grid[r][c]+Math.min(left,right);
        return memo[r][c];
    }
    int tabulation(int[][]grid){
        int m=grid.length;
        int n=grid[0].length;
        int[][]dp=new int[m][n];
        dp[m-1][n-1]=grid[m-1][n-1];
        for(int i=m-1;i>=0;i--){
            for(int j=n-1;j>=0;j--){
                if(i==m-1 && j==n-1)continue;
                int down=Integer.MAX_VALUE;
                int right=Integer.MAX_VALUE;
                if(i+1<m)down=dp[i+1][j];
                if(j+1<n)right=dp[i][j+1];
                dp[i][j]=grid[i][j]+Math.min(down,right);
            }
        }
        return dp[0][0];
    }
}