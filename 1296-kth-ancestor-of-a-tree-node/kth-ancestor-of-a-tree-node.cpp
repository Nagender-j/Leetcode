class TreeAncestor {
public:
    vector<vector<int>> lca;
    TreeAncestor(int n, vector<int>& parent) {
        int maxJumps = log2(n);
        lca = vector<vector<int>>(n+1, vector<int>(maxJumps+1, -1));

        for(int i = 0; i < n; i++) {
            lca[i][0] = parent[i];
        }

        cout<< maxJumps<<" "<<endl;
        for(int j = 1; j <= maxJumps; j++) {
            for(int i = 0; i < n; i++) {
                //dp formula 2^i = 2 * 2^(i-1), so that means just go to 2^(i-1) and ask who is it's parent 
                if(lca[i][j-1] != -1) {
                    int middleNode = lca[i][j-1];
                    lca[i][j] = lca[middleNode][j-1];
                }
               
            }
        }

    }
    
    int getKthAncestor(int node, int k) {
        // cout<<"node : " << node<<endl;
        while(k > 0) {
            if(node == -1) return node;
            int j = log2(k);
            node = lca[node][j];
            k -= (1<<j);
        }

        // cout<<endl;

        return node;
    }
};

/**
 * Your TreeAncestor object will be instantiated and called as such:
 * TreeAncestor* obj = new TreeAncestor(n, parent);
 * int param_1 = obj->getKthAncestor(node,k);
 */