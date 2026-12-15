package github_dsa_lab.DoublyLinkedList;
class Node{
    int val;
    Node next;
    Node prev;
}
public class removeduplicates {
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
    public static Node deleteduplicate(Node head){
        Node temp=head;
        while(temp!=null && temp.next!=null){
            if(temp.val==temp.next.val){
                temp.next=temp.next.next;
                if(temp.next!=null){
                    temp.next.prev=temp;
                }
            }
            else{
                temp=temp.next;
            }
        }
        return head;
    }
    public static void main(String[] args) {
        Node head=createDLL();
        head=deleteduplicate(head);
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.val+"<->");
            temp=temp.next;
        }
       
    }
}
