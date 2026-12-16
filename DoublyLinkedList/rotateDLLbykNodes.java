package github_dsa_lab.DoublyLinkedList;
class Node{
    int val;
    Node next;
    Node prev;
}
public class rotateDLLbykNodes {
    static Node createDLL(){
        Node head=null, prev=null;
        for (int i = 0; i < 5; i++) {
            Node newNode = new Node();
            newNode.val=i*10;
            newNode.next=null;
            if(head==null){
                head=newNode;
            }
            if(prev!=null){
                prev.next=newNode;
            }
            newNode.prev=prev;
            prev=newNode;
        }
        return head;
    }
    public static Node rotateDLL(Node head,int k){
        if(head==null || k==0 || head.next==null){
            return head;
        }
        Node tail=head;
        int len=1;
        while(tail.next!=null){
            tail=tail.next;
            len++;
        }
        if(k==len){
            return head;
        }
        Node temp=head;
        for(int i=1;i<k;i++){
            temp=temp.next;
        }
        Node newHead=temp.next;
        
        tail.next=head;
        head.prev=tail;
        
        temp.next=null;
        newHead.prev=null;
        
        return newHead;
    }
    public static void main(String[] args) {
        Node head=createDLL();
        head=rotateDLL(head, 2);
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.val+"<->");
            temp=temp.next;
        }
    }
}
