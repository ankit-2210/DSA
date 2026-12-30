class Solution{
    public String kthDistinct(String[] arr, int k){
        int n=arr.length;

        HashMap<String, Integer> mp=new LinkedHashMap<>();
        for(String s: arr){
            mp.put(s, mp.getOrDefault(s, 0)+1);
        }

        List<String> temp=new ArrayList<>();
        for(Map.Entry<String, Integer> it: mp.entrySet()){
            if(it.getValue() == 1){
                temp.add(it.getKey());
            }
        }

        if(temp.size()<k)
            return "";

        return temp.get(k-1);
        

    }
}