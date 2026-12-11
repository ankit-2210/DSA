class Solution{
    public boolean canMakeSubsequence(String s, String t){
        int n=s.length();
        int m=t.length();

        int[] left=new int[n+1];
        int[] right=new int[n+1];

        left[0]=-1;
        int i=0, j=0;
        while(i<n){
            while(j<m && s.charAt(i) != t.charAt(j)){
                j++;
            }
            
            if(j == m){
                left[i+1]=m;
            }
            else{
                left[i+1]=j;
                j++;
            }

            i++;
        }
        
        right[n]=m;
        i=n-1;
        j=m-1;
        while(i>=0){
            while(j>=0 && s.charAt(i) != t.charAt(j)){
                j--;
            }
            
            if(j<0){
                right[i]=-1;
            }
            else{
                right[i]=j;
                j--;
            }

            i--;
        }

        if(left[n]<m)
            return true;

        for(i=0; i<n; i++){
            if(left[i]<right[i+1]-1)
                return true;
        }

        return false;


    }
}