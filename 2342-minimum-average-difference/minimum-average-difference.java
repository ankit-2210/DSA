class Solution{
    public int minimumAverageDifference(int[] nums){
        int n=nums.length;

        long[] prefix=new long[n];
        prefix[0]=nums[0];
        for(int i=1; i<n; i++){
            prefix[i]=prefix[i-1]+nums[i];
        }

        long mn=Long.MAX_VALUE;
        int mnIdx=0;
        for(int i=0; i<n; i++){
            long first=prefix[i]/(i+1);
            long second=(i == n-1) ? 0 : (prefix[n-1]-prefix[i])/(n -i-1);

            long diff=Math.abs(first-second);
            if(diff<mn){
                mn=diff;
                mnIdx=i;
            }
        }

        return mnIdx;


    }
}