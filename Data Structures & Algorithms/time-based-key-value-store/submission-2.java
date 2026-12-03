class TimeMap {

    HashMap<String,List<Pair>> map;

    public TimeMap() {
        map= new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        map.putIfAbsent(key,new ArrayList<>());
        map.get(key).add(new Pair(value,timestamp));
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key))
            return "";
        
        List<Pair> list= map.get(key);
        int l=0;
        int r=list.size()-1;
        int mid,ans=-1;

        while(l<=r){
            mid=l+(r-l)/2;

            if(list.get(mid).timestamp <= timestamp){
                ans=mid;
                l=mid+1;
            }
            else
                r=mid-1;
                
        }
        return ans==-1?"":list.get(ans).val;
    }
}


class Pair{
    String val;
    int timestamp;

    Pair(String val, int timestamp){
        this.val=val;
        this.timestamp=timestamp;
    }
}
