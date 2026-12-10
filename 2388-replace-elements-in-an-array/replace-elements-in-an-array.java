class Solution{
    public int[] arrayChange(int[] nums, int[][] op){
        int n=nums.length;
        int m=op.length;

        HashMap<Integer, Integer> mp=new HashMap<>();
        for(int i=0; i<n; i++){
            mp.put(nums[i], i);
        }

        for(int[] it: op){
            int idx=mp.get(it[0]);
            mp.put(it[0], -1);

            nums[idx]=it[1];
            mp.put(it[1], idx);
        }

        return nums;
    }
}