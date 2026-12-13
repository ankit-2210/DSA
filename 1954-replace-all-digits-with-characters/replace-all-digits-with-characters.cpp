class Solution{
public:
    string replaceDigits(string s){
        int n=s.size();

        for(int i=1; i<n; i+=2){
            int sh=s[i]-'0';
            char ch=s[i-1]-'0'+sh;
            s[i]=ch+'0';
        }

        return s;
    }
};