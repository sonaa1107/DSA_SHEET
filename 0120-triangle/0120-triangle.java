class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n=triangle.size();
        int[][]dp=new int[n][n];
        //Base Case
        for(int i=0;i<n;i++){
            dp[n-1][i]=triangle.get(n-1).get(i);
        }
        //think for i how many j are there
        for(int i=n-2;i>=0;i--){
            for(int j=i;j>=0;j--){
                int down=dp[i+1][j];
                int dia=dp[i+1][j+1];
                dp[i][j]=triangle.get(i).get(j)+Math.min(down,dia);
            }
        }
        return dp[0][0];
    }
    // int memoization(List<List<Integer>> triangle){
    //     int n=triangle.size();
    //     int[][]memo=new int[n][n];
    //     for(int[]row:memo){
    //         Arrays.fill(row,-1);
    //     }
    //     return helper(triangle,0,0,memo);
    // }
    // int helper(List<List<Integer>> triangle,int i,int j,int[][]memo){
    //     int n=triangle.size();
    //     if(i==n-1)return triangle.get(n-1).get(j);
    //     if(memo[i][j]!=-1)return memo[i][j];
    //     int down=helper(triangle,i+1,j,memo);
    //     int dia=helper(triangle,i+1,j+1,memo);
    //     return memo[i][j]=triangle.get(i).get(j)+Math.min(down,dia);
    // }
}