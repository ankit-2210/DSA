class Solution{
    public int lengthOfLongestSubstring(String s){
        int n=s.length();

        int res=0;
        HashMap<Character, Integer> mp=new HashMap<>();
        int i=0, j=0;
        while(j<n){
            char right=s.charAt(j);
            mp.put(right, mp.getOrDefault(right, 0)+1);

            while(i<=j && mp.get(right)>1){
                char left=s.charAt(i);
                mp.put(left, mp.get(left)-1);
                i++;
            }

            res=Math.max(res, j-i+1);
            j++;
        }

        return res;

    }
}