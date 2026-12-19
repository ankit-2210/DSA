class Solution{
public:
    bool isPrefixString(string s, vector<string> &w){
        int n=s.size();

        string str="";
        for(auto word: w){
            str+=word;

            if(str.size() == n)
                return str == s;

            if(str.size()>n)
                return false;
        }

        return false;
    }
};