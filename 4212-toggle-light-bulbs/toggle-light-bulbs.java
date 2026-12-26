class Solution{
    public List<Integer> toggleLightBulbs(List<Integer> b){
        int n=b.size();

        int[] temp=new int[101];
        Arrays.fill(temp, 0);
        for(int i=0; i<n; i++){
            if(temp[b.get(i)] == 0){
                temp[b.get(i)]=1;
            }
            else if(temp[b.get(i)] == 1){
                temp[b.get(i)]=0;
            }
        }

        List<Integer> res=new ArrayList<>();
        for(int i=1; i<=100; i++){
            if(temp[i] == 1){
                res.add(i);
            }
        }

        return res;

    }
}