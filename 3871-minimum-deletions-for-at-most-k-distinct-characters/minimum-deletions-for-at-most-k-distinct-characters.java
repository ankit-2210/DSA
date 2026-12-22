class Solution{
    public int minDeletion(String s, int k){
        int n=s.length();

        HashMap<Character, Integer> mp=new HashMap<>();
        for(char ch: s.toCharArray()){
            mp.put(ch, mp.getOrDefault(ch, 0)+1);
        }   

        int d=mp.size();
        if(d<=k)
            return 0;
        
        ArrayList<Integer> temp=new ArrayList<>(mp.values());
        Collections.sort(temp);

        int res=0;
        int r=d-k;
        int i=0;
        while(i<r){
            res += temp.get(i);
            i++;
        }

        return res;

    }
}