class Solution {
public:
    long long minimumRemoval(vector<int>&a ) {

        int n = a.size();
        sort(a.begin(), a.end());

        long long  leftSum = 0;
        long long totalSum = accumulate(a.begin(), a.end(), 0LL);
        // cout<<totalSum;
        // check for each i , if i have to make all equal to a[i];
        // take all sum before i and strip all items above a[i] in right
        long long res = totalSum;

        for(int i = 0; i < n; i++) {
            long long rightSum = totalSum - a[i] - leftSum;
            long long noOfItemTOright = n-i-1;
            long long totalStrippedVal = rightSum - noOfItemTOright*a[i];
            long long ires = leftSum + totalStrippedVal;
            leftSum += a[i];
            res = min(res, ires);

        }

        
        return res;
        
    }
};