class Solution {
    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer,Integer> map= new HashMap<>();
        List<Integer> res= new ArrayList<>();
        int val=nums.length/3;

        for(int n:nums)
            map.put(n,map.getOrDefault(n,0)+1);

        for(int i:map.keySet()){
            if(map.get(i)>val)
                res.add(i);
        }
        return res;
    }
}