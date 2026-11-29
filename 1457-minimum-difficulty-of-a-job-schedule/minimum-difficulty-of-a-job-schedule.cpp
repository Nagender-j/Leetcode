class Solution {
public:
int inf = 1e8;
int dp[301][11][1001];
    int solve(int i, int mxOfSegment, int d, vector<int> &jobDifficulty) {
        
        if(d==0) {
            return inf;
        }

        if(i == jobDifficulty.size()) {
            if(d == 1) {
                return mxOfSegment;
            }

            return inf;
        }

        if(dp[i][d][mxOfSegment] != -1) return dp[i][d][mxOfSegment];

        // 2 options, take the current element into previous segment or start a new segment
        
        // take into prev segment i.e no new segment
        int op1 = solve(i+1, max(mxOfSegment, jobDifficulty[i]), d, jobDifficulty);

        // create a new  segment  segment
        int op2 = mxOfSegment + solve(i+1, jobDifficulty[i], d-1, jobDifficulty);

        int res = min(op1, op2);
        return dp[i][d][mxOfSegment] = res;

    }
    int minDifficulty(vector<int>& jobDifficulty, int d) {
        int n = jobDifficulty.size();
        
        if(d > n) return -1;

        memset(dp, -1, sizeof(dp));

        return solve(1, jobDifficulty[0], d, jobDifficulty);
        
       
    }
};