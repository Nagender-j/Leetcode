class FileSystem {
public:
    map<string, int> mp;
    FileSystem() {
        
    }
    
    bool createPath(string path, int value) {
        vector<string> parts = getPathParts(path);
        int cnt = 0;
        string temp = "";
        for(string part : parts) {
            temp += part;
            if(mp.count(temp) == 0) {
                cnt++;
            }
        }

        if(cnt == 0 || cnt > 1) return false;

        mp[path] = value;
        return true;

    }
    
    int get(string path) {
        
        if(mp.count(path)) {
            return mp[path];
        }

        return -1;
        
    }

    vector<string> getPathParts(string path) {
        vector<string> res;
        string temp = "";
        for(char c: path) {
            if(c == '/' && temp != "") {
                res.push_back(temp);
                temp = "/";
            } else {
                temp += c;
            }
        }

        if(temp != "") res.push_back(temp);
        return res;
    }
};

/**
 * Your FileSystem object will be instantiated and called as such:
 * FileSystem* obj = new FileSystem();
 * bool param_1 = obj->createPath(path,value);
 * int param_2 = obj->get(path);
 */