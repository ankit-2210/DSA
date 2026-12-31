class Solution{
    public int findCenter(int[][] e){
        int n=e.length;
        if(n == 0)
            return -1;

        int[] temp=new int[n+2];
        for(int it[]: e){
            temp[it[0]]++;
            temp[it[1]]++;
        }

        for(int i=1; i<=n+1; i++){
            if(temp[i] == n)
                return i;
        }

        return -1;
    }
}