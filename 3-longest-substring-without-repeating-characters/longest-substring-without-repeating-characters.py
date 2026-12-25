class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        n=len(s)

        res=0
        mp={}
        i=0
        j=0;
        while j<n:
            mp[s[j]]=mp.get(s[j], 0)+1;
            while i<=j and mp[s[j]]>1:
                mp[s[i]]=mp.get(s[i], 0)-1
                i+=1

            res=max(res, j-i+1)
            j+=1

        return res