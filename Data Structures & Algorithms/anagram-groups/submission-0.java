class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList<>();

        HashMap<String,List<String>> map= new HashMap<>();
        for(String s:strs){
            char[] chararr= s.toCharArray();
            Arrays.sort(chararr);
            String sorted=new String(chararr);

            map.putIfAbsent(sorted,new ArrayList<>());
            map.get(sorted).add(s);
        }

        for(String s:map.keySet())
            ans.add(map.get(s));

        return ans;
    }
}
