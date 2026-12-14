package github_dsa_lab.DoublyLinkedList;
class Node{
    int val;
    Node next;
    Node prev;
}
public class main {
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
    static Node insertBegEnd(Node head){
        int data=999;
        Node newNode = new Node();
        newNode.val=data;

        newNode.next=head;
        head.prev=newNode;
        head=newNode;
        return head;
    }
    static Node insertBtw(Node head, int num, int idx){
        Node temp=head;
        for (int i = 0; i < idx; i++) {
            temp=temp.next;
        }
        Node newNode=new Node();
        newNode.val=num;
        newNode.next=temp.next;
        newNode.prev=temp;
        temp.next.prev=newNode;
        temp.next=newNode;
        return head;

    }

    public static void main(String[] args) {
        Node main=createDLL();
        Node simple=insertBegEnd(main);
        Node head=insertBtw(simple,34,2);
        Node temp=head;
        Node tail=null;
        while(temp!=null){
            System.out.print(temp.val+"<->");
            tail=temp;
            temp=temp.next;
        }
        System.out.println();
        temp=tail;
        while (temp!=null) {
            System.out.print(temp.val+"<->");
            temp=temp.prev;
        }

    }
    
}

