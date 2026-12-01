class MyHashSet {

    ArrayList<Integer> arrlist= new ArrayList<>();

    public MyHashSet() {
        this.arrlist=arrlist;
    }
    
    public void add(int key) {
        int flag=0;
        if(arrlist.size()>0){
            for(int a:arrlist){
                if(key==a){
                    flag=1;
                    break;
                }
            }
            if(flag==0)
                arrlist.add(key);
        }
        else
            arrlist.add(key);
    }
    
    public void remove(int key) {
        if(arrlist.contains(key))
            arrlist.remove(Integer.valueOf(key));
    }
    
    public boolean contains(int key) {
        return arrlist.contains(key);
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */