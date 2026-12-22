from collections import Counter

class Solution:
    def minDeletion(self, s: str, k: int) -> int:
        mp=Counter(s)
        d=len(mp)
        if d<=k:
            return 0
        
        temp=sorted(mp.values())

        res=0
        r=d-k
        i=0
        while i<r:
            res += temp[i]
            i+=1

        return res