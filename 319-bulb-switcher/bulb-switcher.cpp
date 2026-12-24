class Solution{
public:
    int bulbSwitch(int n){
        
        int res=0;
        int t=1;
        while(t*t<=n){
            t+=1;
            res++;
        }

        return res;

    }
};