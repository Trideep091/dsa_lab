package github_dsa_lab.DoublyLinkedList;
class Node{
    int val;
    Node next;
    Node prev;
}
public class deleteoccuranceofakeyinDLL {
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
    public static Node deleteOccurance(Node head, int x){
        Node temp=head;
        while(temp!=null){
            if(temp.val==x){
                if(temp.prev==null){
                    head=temp.next;
                }
                else{
                    temp.prev.next=temp.next;
                }
                if (temp.next!=null) {
                    temp.next.prev=temp.prev;
                }
            }
            temp=temp.next;
        }
        return head;
    }
    public static void main(String[] args) {
        Node head=createDLL();
        head=deleteOccurance(head, 20);
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.val+"<->");
            temp=temp.next;
        }
       
    }
}
