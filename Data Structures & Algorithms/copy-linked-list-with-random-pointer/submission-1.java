/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        HashMap<Node,Node> map= new HashMap<>();

        //first pass just create newnode with value alone and put (old,new) node in hashmap
        Node temp=head;
        while(temp!=null){
            Node newnode=new Node(temp.val);
            map.put(temp,newnode);
            temp=temp.next;
        }

        temp=head;
        while(temp!=null){
            Node tempnew=map.get(temp);
            tempnew.next=map.get(temp.next);
            tempnew.random=map.get(temp.random);
            temp=temp.next;
        }
        

        return map.get(head);
    }
}
