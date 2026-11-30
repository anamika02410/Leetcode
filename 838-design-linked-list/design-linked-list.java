class MyLinkedList {
        public class Node {
        int val;
        Node next;
    }
    private Node head;
    private int size;
    private Node tail;
    public MyLinkedList() {
 size=0;
    }
    
    public int get(int index) {
        if(index<0 || index>=size){
            return -1;
        }
        Node temp=head;
        for(int i=0;i<index;i++){
            temp=temp.next;
        }
        return temp.val;
    }
    
    public void addAtHead(int val) {
         Node nn=new Node();
        nn.val=val;
        if(size==0){
            head=nn;
            tail=nn;
            size++;
        }
        else{
            nn.next=head;
            head=nn;
            size++;
        }
    }
    
    public void addAtTail(int val) {
if(size==0){
            addAtHead(val);
        }
        else {
            Node n = new Node();
            n.val=val;
            tail.next=n;
            tail=n;
            size++;
        }
    }
    
    public void addAtIndex(int index, int val) {
        if(index<0 || index>size){
            return;
        }
        if(index==0){
            addAtHead(val);
            return;
        }
       if(index==size){
            addAtTail(val);
            return;
        }
    
           Node kth=head;
           for(int i=0;i<index-1;i++){
            kth=kth.next;
           }
           Node nn=new Node();
           nn.val=val;
           nn.next=kth.next;
           kth.next=nn;
        
       size++;
    }
    
    public void deleteAtIndex(int index) {
        if(index<0 || index>=size){
            return;
        }
        if(index==0){
            head=head.next;
            size--;
            if(size==0){
                tail=null;
            }
            return;
        }
          Node prev=head;
        for(int i=0;i<index-1;i++){
            prev=prev.next;
        }
       
            Node temp=prev.next;
           prev.next=temp.next;
            if(temp==tail){
                tail=prev;
            }
            size--;
    
}
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */