class Solution{
public:
    int lengthOfLongestSubstring(string s){
        int n=s.size();

        int res=0;
        map<char, int> mp;
        int i=0, j=0;
        while(j<n){
            mp[s[j]]++;

            while(i<=j && mp[s[j]]>1){
                mp[s[i]]--;
                i++;
            }

            res=max(res, j-i+1);
            j++;
        }

        return res;
    }
};