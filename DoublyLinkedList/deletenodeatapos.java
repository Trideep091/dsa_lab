package github_dsa_lab.DoublyLinkedList;
class Node{
    int val;
    Node next;
    Node prev;
}
public class deletenodeatapos {
    static Node createDLL(){
        Node head=null;
        Node prev=null;
        for (int i = 0; i < 10; i++) {
            Node newNode=new Node();
            newNode.val=i*10;
            newNode.next=null;
            if (head==null) {
                head=newNode;
            }
            if (prev!=null) {
                prev.next=newNode;
            }
            newNode.prev=prev;
            prev=newNode;
        } 
        return head;
    }
    public static Node deleteNode(Node head, int pos){
        
        Node temp=head;
        if(pos==1){
            head=head.next;
            if(head!=null){
                head.prev=null;
            }
            return head;
        }
        for (int i = 1; i < pos; i++) {
            temp=temp.next;
        }
        if(temp.prev!=null){
            temp.prev.next=temp.next;
        }
        if(temp.next!=null){
            temp.next.prev=temp.prev;
        }
        return head;
    }
    public static void main(String[] args) {
        Node head=createDLL();
        Node main=deleteNode(head,5);
        Node temp=main;
        
        while(temp!=null){
            System.out.print(temp.val+"<->");
            temp=temp.next;
        }

        

    }
}
