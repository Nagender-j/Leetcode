class Solution {
    
    public int minDifficulty(int[] jobDifficulty, int d) {
      int n = jobDifficulty.length;

      if(n < d) return -1;

      int [][][] dp = new int[n+1][d+1][1001];
      
      for(int i = 0 ; i <= n; i++) {
        for(int j = 0; j <= d; j++) {
            // for(int k = 0; k <= 1000; k++) {
            //     dp[i][j][k] = -1;
            // }
            Arrays.fill(dp[i][j], -1);
        }
      }

      return solve(1, jobDifficulty[0], d, jobDifficulty, dp);
    }

    int inf = (int)1e8;

    private int solve(int i, int mxOfSegment, int d, int[] jobDifficulty, int[][][] dp) {
        
        if(d==0) {
            return inf;
        }

        if(i == jobDifficulty.length) {
            if(d == 1) {
                return mxOfSegment;
            }

            return inf;
        }

        if(dp[i][d][mxOfSegment] != -1) return dp[i][d][mxOfSegment];

        // 2 options, take the current element into previous segment or start a new segment
        
        // take into prev segment i.e no new segment
        int op1 = solve(i+1, Math.max(mxOfSegment, jobDifficulty[i]), d, jobDifficulty, dp);

        // create a new  segment  segment
        int op2 = mxOfSegment + solve(i+1, jobDifficulty[i], d-1, jobDifficulty, dp);

        int res = Math.min(op1, op2);
        return dp[i][d][mxOfSegment] = res;

    }
}

