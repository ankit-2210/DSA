#define ll long long int

class Solution{
public:
    int minimumAverageDifference(vector<int> &nums){
        int n=nums.size();

        vector<ll> prefix(n);
        prefix[0]=nums[0];
        for(int i=1; i<n; i++){
            prefix[i]=prefix[i-1]+nums[i];
        }

        ll mn=LLONG_MAX;
        int mnIdx=0;
        for(int i=0; i<n; i++){
            ll first=prefix[i]/(i+1);
            ll second=(i == n-1) ? 0 : (prefix[n-1]-prefix[i])/(n -i-1);

            ll diff=abs(first-second);
            if(diff<mn){
                mn=diff;
                mnIdx=i;
            }
        }

        return mnIdx;
    }
};