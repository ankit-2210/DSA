class Solution{
    public boolean isPrefixString(String s, String[] w){
        int n=s.length();

        StringBuilder str=new StringBuilder();
        for(String word: w){
            str.append(word);

            if(str.length() == n)
                return str.toString().equals(s);

            if(str.length()>n)
                return false;
        }

        return false;

    }
}