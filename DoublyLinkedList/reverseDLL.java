package github_dsa_lab.DoublyLinkedList;
class Node{
    int val;
    Node next;
    Node prev;
}
public class reverseDLL {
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

    public static void main(String[] args) {
        Node head=createDLL();
        Node temp=head;
        Node tail=null;
        while(temp.next!=null){
            temp=temp.next;
            tail=temp;
        }
       temp=tail;
        while (temp!=null) {
            System.out.print(temp.val+"<->");
            temp=temp.prev;
        }
    }
}
