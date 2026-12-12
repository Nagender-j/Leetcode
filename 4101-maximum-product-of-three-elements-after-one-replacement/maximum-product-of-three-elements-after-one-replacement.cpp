class Solution {
public:
    long long mx = 1e5;
    long long mn = -1e5;
    void multiplier(long long &op1) {
        if(op1 < 0) {
            op1 *= mn;
        } else {
            op1 *= mx;
        } 
    }
    long long maxProduct(vector<int>& a) {
        sort(a.begin(), a.end());
        int n = a.size();
        
        long long op1 = a[n-1] * 1LL* a[n-2];
        long long op2 = a[0] *1LL * a[1];
        long long op3 = a[0]*1LL*a[n-1];

        multiplier(op1);
        multiplier(op2);
        multiplier(op3);
        return max({op1, op2, op3});
    }
};