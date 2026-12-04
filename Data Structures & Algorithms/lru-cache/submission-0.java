class LRUCache {

    class Node{
        int key,val;
        Node next,prev;

        Node(int key,int val){
            this.key=key;
            this.val=val;
        }
    }

    HashMap<Integer,Node> map= new HashMap<>();
    Node head=new Node(0,0);
    Node tail=new Node(0,0);

    int capacity;

    public LRUCache(int capacity) {
        this.capacity=capacity;
        head.next=tail;
        tail.prev=head;
    }

    private void remove(Node node){
        node.prev.next=node.next;
        node.next.prev=node.prev;
    }

    private void addNode(Node node){
        Node last=tail.prev;

        last.next=node;
        node.prev=last;

        node.next=tail;
        tail.prev=node;
    }
    
    public int get(int key) {
        if(!map.containsKey(key))
            return -1;
        
        Node node=map.get(key);

        //change as mru
        remove(node);
        addNode(node);

        return node.val;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node node=map.get(key);
            node.val=value;

            remove(node);
            addNode(node);
        }
        else{
            if(map.size()==capacity){
                Node lru= head.next;
                remove(lru);
                map.remove(lru.key);
            }

            Node newnode=new Node(key,value);
            map.put(key,newnode);
            addNode(newnode);
        }
    }
}
