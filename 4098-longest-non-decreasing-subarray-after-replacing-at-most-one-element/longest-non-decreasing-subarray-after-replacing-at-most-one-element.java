class Solution{
    public int longestSubarray(int[] nums){
        int n=nums.length;

        int[] left=new int[n];
        Arrays.fill(left, 1);

        int[] right=new int[n];
        Arrays.fill(right, 1);

        for(int i=1; i<n; i++){
            if(nums[i]>=nums[i-1]){
                left[i]=left[i-1]+1;
            }
        }

        for(int i=n-2; i>=0; i--){
            if(nums[i]<=nums[i+1]){
                right[i]=right[i+1]+1;
            }
        }

        int res=1;
        for(int i=0; i<n; i++){
            if(i>0 && i<n-1 && nums[i-1]<=nums[i+1]){
                res=Math.max(res, left[i-1]+right[i+1]+1);
            }
            else{
                if(i>0){
                    res=Math.max(res, left[i-1]+1);
                }
                if(i<n-1){
                    res=Math.max(res, right[i+1]+1);
                }
            }
        }

        return res;

    }
}