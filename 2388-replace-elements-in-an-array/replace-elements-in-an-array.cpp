class Solution{
public:
    vector<int> arrayChange(vector<int> &nums, vector<vector<int>> &op){
        int n=nums.size();
        int m=op.size();

        map<int, int> mp;
        for(int i=0; i<n; i++){
            mp[nums[i]]=i;
        }

        for(auto it: op){
            int idx=mp[it[0]];
            mp[it[0]]=-1;

            nums[idx]=it[1];
            mp[it[1]]=idx;
        }

        return nums;
    }
};